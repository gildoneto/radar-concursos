package br.com.davi.radarconcursos.config;

import br.com.davi.radarconcursos.model.Concurso;
import br.com.davi.radarconcursos.repository.ConcursoRepository;
import java.time.LocalDate;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DadosIniciais {

    @Bean
    ApplicationRunner carregarConcursosDeExemplo(ConcursoRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }

            repository.save(new Concurso(
                    "Concurso demonstrativo de analista",
                    "Instituto Brasileiro de Exemplo",
                    "Analista administrativo",
                    "Brasília - DF",
                    LocalDate.of(2027, 1, 5),
                    LocalDate.of(2027, 2, 5),
                    LocalDate.of(2027, 4, 12),
                    ""));
            repository.save(new Concurso(
                    "Concurso demonstrativo de técnico",
                    "Prefeitura de Exemplo",
                    "Técnico em gestão pública",
                    "Curitiba - PR",
                    LocalDate.of(2027, 2, 10),
                    LocalDate.of(2027, 3, 10),
                    LocalDate.of(2027, 5, 16),
                    ""));
        };
    }
}
