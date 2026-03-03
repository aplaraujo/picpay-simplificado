package io.github.aplaraujo.services;

import io.github.aplaraujo.infrastructure.entities.Usuario;
import io.github.aplaraujo.infrastructure.exceptions.UserNotFoundException;
import io.github.aplaraujo.infrastructure.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioRepository repository;

    public Usuario buscarUsuarioPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new UserNotFoundException("Usuário não encontrado!"));
    }
}
