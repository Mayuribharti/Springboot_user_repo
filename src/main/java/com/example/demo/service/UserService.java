package com.example.demo.service;

import com.example.demo.pojo.User;
import com.example.demo.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepo userRepo;

    public User createUser(User user) {
        return userRepo.save(user);
    }

    public List<User> getAllUser() {
        return userRepo.findAll();
    }

    public Optional<User> getUserById(Long userId) {
        return userRepo.findById(userId);
    }

    public void deleteById(Long userId) {
         userRepo.deleteById(userId);
    }

    public void updateById( User user,Long user_id ) {
        userRepo.save(user);
    }

    public Optional<User> getUserByFirst_name(String first_name) {
      return  userRepo.findByName(first_name);
    }
}
