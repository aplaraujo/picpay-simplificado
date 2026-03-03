package io.github.aplaraujo.services;

import io.github.aplaraujo.infrastructure.clients.AutorizacaoClient;
import io.github.aplaraujo.infrastructure.clients.NotificacaoClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class NotificacaoService {
    private final NotificacaoClient client;

    public void enviarNotificacao() {
        client.enviarNotificacao();
    }
}
