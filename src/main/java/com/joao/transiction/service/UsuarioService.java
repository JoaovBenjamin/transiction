package com.joao.transiction.service;

import com.joao.transiction.exceptions.UserNotFound;
import com.joao.transiction.model.Usuario;
import com.joao.transiction.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public Usuario buscarUsuario(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new UserNotFound("Usuario não encontrado"));
    }
}
