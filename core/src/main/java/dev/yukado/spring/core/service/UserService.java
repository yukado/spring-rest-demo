package dev.yukado.spring.core.service;

import dev.yukado.spring.api.dto.UserDto;

import java.util.List;

public interface UserService {
    List<UserDto> getAllUsers();
    void registerUser(UserDto userDto);
}
