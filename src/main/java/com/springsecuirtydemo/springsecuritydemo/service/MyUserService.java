package com.springsecuirtydemo.springsecuritydemo.service;

import com.springsecuirtydemo.springsecuritydemo.model.MyUser;
import com.springsecuirtydemo.springsecuritydemo.repository.MyUserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MyUserService {

    @Autowired
    MyUserRepo myUserRepo;

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtService jwtService;

    public List<MyUser> getUsers() {
        return myUserRepo.findAll();
    }

    public MyUser registerUser(MyUser user) {

        user.setPassword(encoder.encode(user.getPassword()));
        return myUserRepo.save(user);
    }

    public String verify(MyUser user) {

        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));

        if (authentication.isAuthenticated()) {

            String s = jwtService.generateToken(user.getUsername());
            System.out.println(s);
            return s;
        }
        return "fail";

    }
}
