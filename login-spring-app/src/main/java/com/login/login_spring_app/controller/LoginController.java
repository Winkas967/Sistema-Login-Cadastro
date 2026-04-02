package com.login.login_spring_app.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login.login_spring_app.model.Usuario;



@RestController
@RequestMapping("/api")
public class LoginController {

    @PostMapping("/login")
    public String login(@RequestBody Usuario usuario){

        if("admin".equals(usuario.getUsuario()) && "1234".equals(usuario.getSenha())){
            return "Login sucesso!";
        }else {
            return "Usuário ou senha inválidos.";
        }
    }
}
