package io.github.aplaraujo.infrastructure.repositories;

import io.github.aplaraujo.infrastructure.entities.Carteira;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarteiraRepository extends JpaRepository<Carteira, Long> {
}
