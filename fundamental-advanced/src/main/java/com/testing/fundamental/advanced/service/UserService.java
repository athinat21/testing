package com.testing.fundamental.advanced.service;

import com.testing.fundamental.advanced.model.User;
import com.testing.fundamental.advanced.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.regex.Pattern;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public User createUser(String name, int age, String email){
        if (age < 18){
            throw new IllegalArgumentException("User duhet te jete te pakten 18 vjec!");
        }

        if (name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Emri smund te jete bosh!");
        }

        if (email == null || !Pattern.matches("^[A-Za-z0-9+_.-]+@(.+)$", email)){
            throw new IllegalArgumentException("Email nk eshte ne formatin e duhur!");
        }
        User user = new User(name, age, email);
        return userRepository.save(user);
    }

    public User updateUser(Long id, String name, int age, String email){
        User user = userRepository.findById(id).orElseThrow(() ->
                new IllegalArgumentException("User nk ekziston!"));
        user.setName(name);
        user.setAge(age);
        user.setEmail(email);
        return userRepository.save(user);
    }

    public void deleteUser(Long id){
        User user = userRepository.findById(id).orElseThrow(() ->
                new IllegalArgumentException("User nk ekziston!"));
        userRepository.delete(user);
    }
}
