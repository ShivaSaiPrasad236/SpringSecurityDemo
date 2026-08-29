package com.springsecuirtydemo.springsecuritydemo.controller;

import com.springsecuirtydemo.springsecuritydemo.model.MyUser;
import com.springsecuirtydemo.springsecuritydemo.service.MyUserDetailsService;
import com.springsecuirtydemo.springsecuritydemo.service.MyUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MyUserDetailsController {

    @Autowired
    MyUserService myUserService;

    @GetMapping("/users")
    public ResponseEntity<List<MyUser>> getUsers(){
        List<MyUser> users = myUserService.getUsers();
        if(users != null)
            return new ResponseEntity<>(users, HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/user")
    public ResponseEntity<?> registerUser(@RequestBody MyUser user){
        try {
            return new ResponseEntity<>(myUserService.registerUser(user), HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/login")
    public String login(@RequestBody MyUser user) {
        System.out.println(user);
        return myUserService.verify(user);
    }


}
