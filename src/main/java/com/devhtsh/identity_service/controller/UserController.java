package com.devhtsh.identity_service.controller;

import com.devhtsh.identity_service.dto.request.ApiResponse;
import com.devhtsh.identity_service.dto.request.UserCreationRequest;
import com.devhtsh.identity_service.dto.request.UserUpdateRequest;
import com.devhtsh.identity_service.dto.response.UserResponse;
import com.devhtsh.identity_service.entity.User;
import com.devhtsh.identity_service.service.UserService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/users")
@RestController
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserController {

    UserService userService;

    @PostMapping
    public ApiResponse<User> createUser(@RequestBody @Valid UserCreationRequest request){
       ApiResponse<User> apiResponse = new ApiResponse<>();

       apiResponse.setResult(userService.createUser(request));

       return apiResponse;
    }

    @GetMapping
    public List<User> getUsers(){
        return userService.getUsers();
    }

    @GetMapping("/{userId}")
    public UserResponse getUser(@PathVariable("userId") String userId){
        return userService.getUser(userId);
    }

    @PutMapping("/{userId}")
    public UserResponse updateUser(@PathVariable("userId") String userId, @RequestBody UserUpdateRequest request){
        return userService.updateUser(userId, request);
    }

    @DeleteMapping("/{userId}")
    public String deleteUser(@PathVariable("userId") String userId){
        userService.deleteUser(userId);

        return "User has been deleted!";
    }
}
