package com.JavaBackend.Services;

import java.util.List;
import java.util.stream.Collectors;

import com.JavaBackend.exceptions.ResourceNotFoundException;
import com.JavaBackend.payloads.UserDto;
import com.JavaBackend.repositories.User_repo;
import org.springframework.beans.factory.annotation.Autowired;
import com.JavaBackend.entities.User;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;
import java.util.UUID;
import org.springframework.web.client.HttpClientErrorException;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private User_repo userRepo;

    @Override
    public UserDto createUser(UserDto userDto) {
        User user = dtoToUser(userDto);
        user.setId(UUID.randomUUID().toString());
        User savedUser = userRepo.save(user);

        return this.userToDto(savedUser);
    }

    @Override
    public UserDto updateUser(UserDto userDto, String userId){
        User user=this.userRepo.findById(userId).orElseThrow(()->new ResourceNotFoundException("user","Id",userId));

        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setAbout(userDto.getAbout());

        User updatedUser =this.userRepo.save(user);
        UserDto userDto1 = this.userToDto(updatedUser);

        return userDto1 ;
    }

    @Override
    public UserDto getUserById(String userId) {
        User user = this.userRepo.findById(userId).orElseThrow(()->new ResourceNotFoundException("user","Id",userId));

         return userToDto(user);
    }

    @Override
    public List<UserDto> getAllUsers() {
        List<User> users = this.userRepo.findAll();
      List<UserDto> userDtos = users.stream().map(user->this.userToDto(user)).collect(Collectors.toList());
        return userDtos;
    }

    @Override
    public void deleteUser(String UserId) {
       User user = this.userRepo.findById(UserId).orElseThrow(()-> new ResourceNotFoundException("User","Id",UserId));
       this.userRepo.delete(user);
    }

    public User dtoToUser(UserDto userDto)
    {
        User user= new User();
//        user.setId(userDto.getId());
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setAbout(userDto.getAbout());
        user.setPassword(userDto.getPassword());
        return user;
    }

    public UserDto userToDto (User user){
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setName(user.getName());
        userDto.setPassword(user.getPassword());
        userDto.setEmail(user.getEmail());
        userDto.setAbout(user.getAbout());
        return userDto;
    }
}
