package org.spring.example.onetomany2.controller;

import jakarta.persistence.Id;
import org.spring.example.onetomany2.entity.User;
import org.spring.example.onetomany2.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/saveUser")
    public User saveUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    @GetMapping("/getUser/{Id}")
    public User getUser(@PathVariable("Id") String userId){
        return userService.getUser(userId);
    }

    @PutMapping("/updateUser")
    public User updateUser(@RequestBody User user){
        return userService.updateUser(user);
    }

    @DeleteMapping("/deleteUser/{Id}")
    public void deleteUser(@PathVariable("Id") String userId){
        userService.deleteUser(userId);
    }



}
