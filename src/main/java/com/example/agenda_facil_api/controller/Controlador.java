package com.example.agenda_facil_api.controller;

import com.example.agenda_facil_api.infrastructure.entity.User;
import com.example.agenda_facil_api.infrastructure.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/users") // todas as rotas vão começar com /usuarios
public class Controlador {

    @Autowired
    private UserRepository userRepository;


    @GetMapping
    public List<User> listarUsuarios() {
        return userRepository.findAll();
    }


    @GetMapping("/{id}")
    public Optional<User> buscarUsuario(@PathVariable UUID id) {
        return userRepository.findById(id);
    }


    @PostMapping
    public User criarUsuario(@RequestBody User user) {
        return userRepository.save(user);
    }


    @PutMapping("/{id}")
    public User atualizarUsuario(@PathVariable UUID id, @RequestBody User userAtualizado) {
        return userRepository.findById(id)
                .map(user -> {
                    user.setEmail(userAtualizado.getEmail());
                    return userRepository.save(user);
                })
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
    }


    @DeleteMapping("/{id}")
    public String deletarUsuario(@PathVariable UUID id) {
        userRepository.deleteById(id);
        return "Usuário removido com sucesso!";
    }
}
