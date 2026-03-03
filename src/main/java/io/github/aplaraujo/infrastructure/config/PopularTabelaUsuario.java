package io.github.aplaraujo.infrastructure.config;

import io.github.aplaraujo.infrastructure.entities.Carteira;
import io.github.aplaraujo.infrastructure.entities.TipoUsuario;
import io.github.aplaraujo.infrastructure.entities.Usuario;
import io.github.aplaraujo.infrastructure.repositories.CarteiraRepository;
import io.github.aplaraujo.infrastructure.repositories.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class PopularTabelaUsuario {

    @Bean
    CommandLineRunner popularBanco(UsuarioRepository usuarioRepository, CarteiraRepository carteiraRepository) {
        return args -> {
            if (usuarioRepository.count() == 0) {
                BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

                Usuario usuario1 = new Usuario(null, "Carla Aline Almeida", "carla.aline.almeida@gustavoscoelho.com.br", "150.953.350-85", encoder.encode("WFquphEhs3"), null, TipoUsuario.COMUM);
                Usuario usuario2 = new Usuario(null, "Ricardo Renan Yago Caldeira", "ricardo_caldeira@prestec.com.br", "207.412.073-70", encoder.encode("XSbWxSQkZA"), null, TipoUsuario.COMUM);
                Usuario lojista = new Usuario(null, "Mercadinho da Esquina", "mercadinhodaesquina@email.com", "13.801.783/0001-54", encoder.encode("123456"), null, TipoUsuario.LOJISTA);

                usuarioRepository.saveAll(List.of(usuario1, usuario2, lojista));

                Carteira carteira1 = new Carteira(null, new BigDecimal("1000.00"), usuario1);
                Carteira carteira2 = new Carteira(null, new BigDecimal("2000.00"), usuario2);
                Carteira carteira3 = new Carteira(null, new BigDecimal("5000.00"), lojista);

                carteiraRepository.saveAll(List.of(carteira1, carteira2, carteira3));

                System.out.println("Usuários e carteiras salvos com sucesso!");
            }
        };
    }
}
