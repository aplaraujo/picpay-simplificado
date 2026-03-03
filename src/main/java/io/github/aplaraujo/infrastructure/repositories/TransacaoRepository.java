package io.github.aplaraujo.infrastructure.repositories;

import io.github.aplaraujo.infrastructure.entities.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {
}
