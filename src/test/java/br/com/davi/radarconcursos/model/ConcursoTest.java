package br.com.davi.radarconcursos.model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class ConcursoTest {

    @Test
    void periodoValidoQuandoInscricoesEProvaEstaoEmOrdem() {
        Concurso concurso = novoConcurso(
                LocalDate.of(2027, 1, 1),
                LocalDate.of(2027, 2, 1),
                LocalDate.of(2027, 3, 1));

        assertTrue(concurso.isPeriodoValido());
    }

    @Test
    void periodoInvalidoQuandoFimDasInscricoesNaoVemDepoisDoInicio() {
        Concurso concurso = novoConcurso(
                LocalDate.of(2027, 2, 1),
                LocalDate.of(2027, 2, 1),
                LocalDate.of(2027, 3, 1));

        assertFalse(concurso.isPeriodoValido());
    }

    @Test
    void periodoInvalidoQuandoProvaAconteceAntesDoFimDasInscricoes() {
        Concurso concurso = novoConcurso(
                LocalDate.of(2027, 1, 1),
                LocalDate.of(2027, 3, 1),
                LocalDate.of(2027, 2, 1));

        assertFalse(concurso.isPeriodoValido());
    }

    private Concurso novoConcurso(LocalDate inicio, LocalDate fim, LocalDate prova) {
        return new Concurso(
                "Concurso de exemplo",
                "Órgão de exemplo",
                "Analista",
                "Brasília - DF",
                inicio,
                fim,
                prova,
                "");
    }
}
