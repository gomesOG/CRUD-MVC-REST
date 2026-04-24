package com.example.demo.service;

import com.example.demo.model.User;
import org.springframework.stereotype.Service;

@Service

public class UserService {

    public User  getUser(){

        //Simulado JSON

        User user = new User();
        user.setName("Gabriel");
        user.setAge(20);

        return user;

    }

}
