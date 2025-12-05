package com.JavaBackend.Services;

import com.JavaBackend.payloads.UserDto;

import java.util.List;

public interface UserService {

    public UserDto createUser(UserDto user);

    public UserDto updateUser(UserDto user, Integer userId);

    public UserDto getUserById(Integer userId);

    public List<UserDto> getAllUsers();

    public void deleteUser(Integer UserId);


}
