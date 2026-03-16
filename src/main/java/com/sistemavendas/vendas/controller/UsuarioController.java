package com.sistemavendas.vendas.controller;

import com.sistemavendas.vendas.model.Usuario;
import com.sistemavendas.vendas.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController 
@RequestMapping("/usuarios") 
public class UsuarioController {

    @Autowired 
    private UsuarioRepository repository;

    
    @PostMapping("/cadastrar") 
    public ResponseEntity<String> cadastrar(@RequestBody Usuario usuario) {
        
        
        Optional<Usuario> usuarioExistente = repository.findByEmail(usuario.getEmail());
        
        if (usuarioExistente.isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erro: E-mail já cadastrado!");
        }
        
        
        repository.save(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body("Usuário cadastrado com sucesso!");
    }

    
    @PostMapping("/login") 
    public ResponseEntity<String> login(@RequestBody Usuario usuario) {
        
        
        Optional<Usuario> usuarioEncontrado = repository.findByEmail(usuario.getEmail());

        
        if (usuarioEncontrado.isPresent() && usuarioEncontrado.get().getSenha().equals(usuario.getSenha())) {
            return ResponseEntity.ok("Login realizado com sucesso! Bem-vindo.");
        }

        
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Erro: E-mail ou senha incorretos!");
    }
}