package com.login.login_spring_app.servicer;

import org.springframework.stereotype.Service;

@Service
public class LoginService {

    public String helloWord(String name){
        return "Hello Word!" + name;
    }
    
}
