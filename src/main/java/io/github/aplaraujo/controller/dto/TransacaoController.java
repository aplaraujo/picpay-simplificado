package io.github.aplaraujo.controller.dto;

import io.github.aplaraujo.services.TransferenciaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transfer")
@RequiredArgsConstructor
public class TransacaoController {
    private final TransferenciaService transferenciaService;

    @PostMapping
    public ResponseEntity<Void> realizarTransacao(@RequestBody TransacaoDTO dto) {
        transferenciaService.transferirValores(dto);
        return ResponseEntity.accepted().build();
    }
}
