package com.bank.digitalbankingsystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.RuntimeBeanNameReference;
import org.springframework.stereotype.Service;

import com.bank.digitalbankingsystem.entity.User;
import com.bank.digitalbankingsystem.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public User createUser(User user) {

        return repository.save(user);
    }
    
    public List<User> getAllUser() {
    	return repository.findAll();
    }
    
    public User getUserById(long id) {
    	return repository.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
    }
    
    public String deleteUserById(long id)
    {
    	repository.deleteById(id);
    	return "User got deleted successfully";
    }
    
    //Update User
    
    public User updateUser(long id, User newUser) {
    	
    	User user = getUserById(id);
    	user.setUsername(newUser.getUsername());
    	user.setPassword(newUser.getPassword());
    	user.setEmail(newUser.getEmail());
    	user.setRole(newUser.getRole());
    	user.setEnabled(newUser.isEnabled());
    	
    	return repository.save(user);
    }
    
    public List<User> findByAll() {
    	return repository.findAll();
    }

    public User getUserByUsername(String username) {
        return repository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
    
}
