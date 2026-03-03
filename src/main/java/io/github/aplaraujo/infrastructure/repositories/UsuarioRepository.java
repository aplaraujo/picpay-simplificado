package io.github.aplaraujo.infrastructure.repositories;

import io.github.aplaraujo.infrastructure.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
