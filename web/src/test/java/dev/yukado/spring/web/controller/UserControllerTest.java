package dev.yukado.spring.web.controller;

import dev.yukado.spring.api.dto.UserDto;
import dev.yukado.spring.core.exception.UserAlreadyExistsException;
import dev.yukado.spring.core.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
@AutoConfigureMockMvc(addFilters = false) // ✅ disables Spring Security filters during test
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Test
    void shouldReturnListOfUsers() throws Exception {
        List<UserDto> users = List.of(
                new UserDto(1L, "Alice", "alice@example.com"),
                new UserDto(2L, "Bob", "bob@example.com")
        );

        when(userService.getAllUsers()).thenReturn(users);

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Alice"))
                .andExpect(jsonPath("$[1].email").value("bob@example.com"));
    }

    @Test
    void shouldRegisterUserSuccessfully() throws Exception {
        String json = """
            {
              "id": 3,
              "name": "Charlie",
              "email": "charlie@example.com"
            }
            """;

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(content().string("User registered"));

        verify(userService).registerUser(new UserDto(3L, "Charlie", "charlie@example.com"));
    }

    @Test
    void shouldReturn400WhenUserDtoIsInvalid() throws Exception {
        String json = """
    {
      "id": null,
      "name": "",
      "email": "invalid-email"
    }
    """;

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.errors.name").value("must not be blank"))
                .andExpect(jsonPath("$.errors.email").value("must be a well-formed email address"));
    }


    @Test
    void shouldReturn500OnUnexpectedError() throws Exception {
        doThrow(new RuntimeException("Unexpected failure"))
                .when(userService).registerUser(any());

        String json = """
        {
          "id": 4,
          "name": "Dora",
          "email": "dora@example.com"
        }
        """;

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.status").value(500))
                .andExpect(jsonPath("$.error").value("Unexpected failure"));
    }

    @Test
    void shouldReturn409WhenUserAlreadyExists() throws Exception {
        doThrow(new UserAlreadyExistsException("User already exists"))
                .when(userService).registerUser(any());

        String json = """
        {
          "id": 5,
          "name": "Eve",
          "email": "eve@example.com"
        }
        """;

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.error").value("User already exists"));
    }
}
