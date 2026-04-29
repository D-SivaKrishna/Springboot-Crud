package com.bank.digitalbankingsystem.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bank.digitalbankingsystem.entity.User;
import com.bank.digitalbankingsystem.service.UserService;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/create")
    public ResponseEntity<User> create(@RequestBody User user) {
    	
        User savedUser = service.createUser(user);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(savedUser);
    }
    
    /*@GetMapping("/findByAll")
    public List<User> findByAll() {
    	return service.getAllUser();
    }*/
    
    @GetMapping("/user/{id}")
    public ResponseEntity<User> getUserById(@PathVariable long id) {
    	
    	User userById = service.getUserById(id);
    	return ResponseEntity.status(HttpStatus.OK).body(userById);
    }
      
    @PutMapping("/updateuser/{id}")
    public User updateUserById(@PathVariable long id,@RequestBody User user) {
    	return service.updateUser(id, user);
    }
    
    @GetMapping("/findByAll")
    public List<User> getAllUsers() {
    	return service.findByAll();
    }
    
    @GetMapping("/users/username/{username}")
    public User getByUsername(@PathVariable String username) {
        return service.getUserByUsername(username);
    }
    
    @DeleteMapping("/delete/{id}")
    public String deleteById(@PathVariable long id) {
    	return service.deleteUserById(id);
}
}