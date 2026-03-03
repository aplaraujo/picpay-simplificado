package io.github.aplaraujo.services;

import io.github.aplaraujo.infrastructure.clients.AutorizacaoClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AutorizacaoService {
    private final AutorizacaoClient client;

    public boolean validaTransferencia() {
        if (Objects.equals(client.validaAutorizacao().data().authorization(), "true")) {
            return true;
        }
        return false;
    }
}
