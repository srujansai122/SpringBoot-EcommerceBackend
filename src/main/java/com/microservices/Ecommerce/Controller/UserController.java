package com.microservices.Ecommerce.Controller;


import com.microservices.Ecommerce.Service.UserService;
import com.microservices.Ecommerce.dtos.UserRequest;
import com.microservices.Ecommerce.dtos.UserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/v1")
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllusers(){
        List<UserResponse> userList=userService.getAllusers();
        return new ResponseEntity<>(userList, HttpStatus.OK);
    }

    @PostMapping("/users")
    public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest userRequest)
    {
        UserResponse savedUser= userService.createUser(userRequest);
        return  ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<?> getuserById(@PathVariable Long userId)
    {
        UserResponse userResponse= userService.getUserById(userId);
        if(userResponse==null)
            return  ResponseEntity.status(HttpStatus.NOT_FOUND).body("User Not found");
        return ResponseEntity.status(HttpStatus.OK).body(userResponse);
    }

    @PutMapping("/users/{userId}")
    public ResponseEntity<?> updateUser(@PathVariable Long userId, @RequestBody UserRequest userRequest)
    {
        UserResponse updateUser= userService.updateUser(userId,userRequest);
        if(updateUser==null)
            return  ResponseEntity.status(HttpStatus.NOT_FOUND).body("User Not found");
        return ResponseEntity.status(HttpStatus.OK).body(updateUser);
    }
}
