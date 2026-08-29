package com.springsecuirtydemo.springsecuritydemo.repository;

import com.springsecuirtydemo.springsecuritydemo.model.MyUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MyUserRepo extends JpaRepository<MyUser, Integer> {


    public MyUser getByUsername(String username);

}
