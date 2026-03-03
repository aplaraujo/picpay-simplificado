package io.github.aplaraujo.services;

import io.github.aplaraujo.controller.dto.TransacaoDTO;
import io.github.aplaraujo.infrastructure.entities.Carteira;
import io.github.aplaraujo.infrastructure.entities.TipoUsuario;
import io.github.aplaraujo.infrastructure.entities.Transacao;
import io.github.aplaraujo.infrastructure.entities.Usuario;
import io.github.aplaraujo.infrastructure.exceptions.BadRequestException;
import io.github.aplaraujo.infrastructure.repositories.TransacaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class TransferenciaService {
    private final UsuarioService service;
    private final AutorizacaoService autorizacaoService;
    private final CarteiraService carteiraService;
    private final TransacaoRepository transacaoRepository;
    private final NotificacaoService notificacaoService;

    @Transactional
    public void transferirValores(TransacaoDTO dto) {
        // Buscar os dados dos usuários (pagador e recebedor)
        Usuario pagador = service.buscarUsuarioPorId(dto.payer());
        Usuario recebedor = service.buscarUsuarioPorId(dto.payee());

        // Verificar se o pagador não é lojista
        validaPagadorLojista(pagador);

        // Verificar se a transferência é válida
        validaSaldoUsuario(pagador, dto.value());
        validaTransferencia();

        // Salvar novo saldo da carteira
        pagador.getCarteira().setSaldo(pagador.getCarteira().getSaldo().subtract(dto.value()));
        atualizarSaldoCarteira(pagador.getCarteira());

        recebedor.getCarteira().setSaldo(pagador.getCarteira().getSaldo().add(dto.value()));
        atualizarSaldoCarteira(recebedor.getCarteira());

        Transacao transacao = Transacao.builder()
                .valor(dto.value())
                .pagador(pagador)
                .recebedor(recebedor)
                .build();

        transacaoRepository.save(transacao);
        enviarNotificacao();
    }

    private void validaPagadorLojista(Usuario usuario) {
        try {
            if (usuario.getTipoUsuario().equals(TipoUsuario.LOJISTA)) throw new IllegalArgumentException("Transação não autorizada para lojistas!");
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    private void validaSaldoUsuario(Usuario usuario, BigDecimal valor) {
        try {
            if (usuario.getCarteira().getSaldo().compareTo(valor) < 0) throw new IllegalArgumentException("Transação não autorizada porque o saldo é insuficiente!");
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    private void validaTransferencia() {
        try {
            if (!autorizacaoService.validaTransferencia()) throw new IllegalArgumentException("Transação não autorizada pela API!");
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    private void atualizarSaldoCarteira(Carteira carteira) {
        carteiraService.salvar(carteira);
    }

    private void enviarNotificacao() {
        try {
            notificacaoService.enviarNotificacao();
        } catch (HttpClientErrorException e) {
            throw new BadRequestException("Erro ao enviar notificação!");
        }
    }
}
