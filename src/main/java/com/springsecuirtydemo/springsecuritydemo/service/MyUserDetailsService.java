package com.springsecuirtydemo.springsecuritydemo.service;

import com.springsecuirtydemo.springsecuritydemo.model.MyUser;
import com.springsecuirtydemo.springsecuritydemo.model.UserPrincipal;
import com.springsecuirtydemo.springsecuritydemo.repository.MyUserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    MyUserRepo myUserRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        MyUser user = myUserRepo.getByUsername(username);
        if(user != null)
            return new UserPrincipal(user);
        else{
            throw new UsernameNotFoundException("User Not Found");
        }
    }


}
