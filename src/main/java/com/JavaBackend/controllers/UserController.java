package com.JavaBackend.controllers;

import com.JavaBackend.Services.UserService;
import com.JavaBackend.payloads.DeleteUserResponse;
import com.JavaBackend.payloads.UserDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // POST API
    @PostMapping("/create-user")
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {
        UserDto createuserDto = this.userService.createUser(userDto);
        return new ResponseEntity<>(createuserDto, HttpStatus.CREATED);
    }

    // GET API
    @GetMapping("/{userId}")
    public ResponseEntity<UserDto> getUserById(@PathVariable String userId) {
        UserDto userDto = this.userService.getUserById(userId);
        return new ResponseEntity<>(userDto, HttpStatus.OK);
    }

    // Simple test endpoint (for debugging)
    @GetMapping("/test")
    public String test() {
        return "API is working";

    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<DeleteUserResponse> deleteUser(@PathVariable String userId) {

        this.userService.deleteUser(userId);

        DeleteUserResponse response = new DeleteUserResponse("User deleted successfully", true);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}

