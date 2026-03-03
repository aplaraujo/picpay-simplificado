package io.github.aplaraujo.services;

import io.github.aplaraujo.infrastructure.entities.Carteira;
import io.github.aplaraujo.infrastructure.repositories.CarteiraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CarteiraService {
    private final CarteiraRepository repository;

    public void salvar(Carteira carteira) {
        repository.save(carteira);
    }
}
