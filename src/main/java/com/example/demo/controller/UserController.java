package com.example.demo.controller;

import com.example.demo.pojo.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequestMapping("/user")
@RestController
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping("/hello")
    public String demo(){
        return "hello";
    }

    @PostMapping("/createUser")
    public User createUser(@RequestBody User user)
    {
        return userService.createUser(user);
    }

    @GetMapping("/getAllUser")
    public List<User> getAllUser(){
        return userService.getAllUser();
    }

    @GetMapping("/getUserById/{user_id}")
    public Optional<User> getUserById(@PathVariable Long user_id){
        return userService.getUserById(user_id);
    }

    @DeleteMapping("/DeleteById/{user_id}")
    public void deleteById(@PathVariable Long user_id){
        userService.deleteById(user_id);
    }

    @PutMapping("/updateUserId/{user_id}")
    public void updateByUerId(@RequestBody User user,@PathVariable Long user_id){
        userService.updateById(user, user_id);
    }

    @GetMapping("/getUserByFirst_name/{first_name}")
    public Optional<User> getUsername(@PathVariable String first_name){
        return userService.getUserByFirst_name(first_name);
    }
}
