package dev.yukado.spring.core.service;

import dev.yukado.spring.api.dto.UserDto;
import dev.yukado.spring.core.exception.UserAlreadyExistsException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{

    @Override
    public List<UserDto> getAllUsers() {
        return List.of(new UserDto(1L, "Alice", "alice@example.com"),
                new UserDto(2L, "Bob", "bob@example.com"));
    }
    @Override
    public void registerUser(UserDto userDto) {
        if ("alice@example.com".equalsIgnoreCase(userDto.email())) {
            throw new UserAlreadyExistsException("User already exists");
        }
        System.out.println("User registered: " + userDto);
    }
}
