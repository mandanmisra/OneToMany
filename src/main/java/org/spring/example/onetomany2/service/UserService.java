package org.spring.example.onetomany2.service;

import org.spring.example.onetomany2.entity.User;
import org.spring.example.onetomany2.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public User saveUser(User user){
        return repository.save(user);
    }

    public User getUser(String userId){
        return repository.findById(userId).get();
    }

    public User updateUser(User user){
         Optional<User> optionalUser = repository.findById(user.getUserId());
         System.out.println("User found = " + optionalUser);
         if(optionalUser.isPresent()){
             User existingUser = optionalUser.get();
             existingUser.setName(user.getName());
             return repository.save(existingUser);
         }else{
             return null;
         }

    }

    public void deleteUser(String userId){
        repository.deleteById(userId);
    }


}