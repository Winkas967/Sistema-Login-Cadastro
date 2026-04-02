package com.login.login_spring_app.controller;

import org.springframework.web.bind.annotation.RestController;

import com.login.login_spring_app.model.Usuario;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api")
public class CadastroController {

    @PostMapping("/cadastro")
    public String cadastro(@RequestBody Usuario usuario){

        String nome = usuario.getUsuario();
        String senha = usuario.getSenha();


        if(nome == null || nome.isEmpty()){
            return "Usuário obrigatório";
        }else{
            return "Usuário " + nome + " cadastrado com sucesso!";
        } 
    }

}
