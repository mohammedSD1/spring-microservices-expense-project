
package com.userservice.userservice.controllers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;




/**
 *
 * @author Mohammed
 */
@RestController
@RequestMapping("/Users")
public class UserController {
    @Autowired
    private  UserService userservice;
    
    @GetMapping("/")
    public ResponseEntity<List<User>> showAllUsers(){
      List<User> users =this.userservice.GetAllUsers();
      return new ResponseEntity(users,HttpStatus.OK);
      
    }
    
    
    @GetMapping("/{id}")
     public ResponseEntity<User> getUserById(){
      User retrievedUser =this.userservice.GetUserById();
      return new ResponseEntity<>(retrievedUser,HttpStatus.OK);
    }
     
      @PostMapping("/add")
     public ResponseEntity<User> addUser(){
      User newUser =this.userservice.addUser();
      return new ResponseEntity<>(newUser,HttpStatus.CREATED);
    }
    
}
