package br.com.davi.radarconcursos.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import br.com.davi.radarconcursos.model.Concurso;
import br.com.davi.radarconcursos.repository.ConcursoRepository;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ConcursoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ConcursoRepository repository;

    @BeforeEach
    void limparConcursos() {
        repository.deleteAll();
    }

    @Test
    void exibePaginaInicialMesmoSemConcursos() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("concursos/lista"))
                .andExpect(content().string(containsString("Nenhum concurso cadastrado")));
    }

    @Test
    void criaConcursoComDadosValidos() throws Exception {
        mockMvc.perform(post("/concursos")
                        .param("nome", "Concurso de teste")
                        .param("orgao", "Órgão de teste")
                        .param("cargo", "Analista")
                        .param("localidade", "Brasília - DF")
                        .param("inicioInscricoes", "2027-01-01")
                        .param("fimInscricoes", "2027-02-01")
                        .param("dataProva", "2027-03-01")
                        .param("linkEdital", ""))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        org.junit.jupiter.api.Assertions.assertEquals(1, repository.count());
    }

    @Test
    void editaEExcluiConcurso() throws Exception {
        Concurso concurso = repository.save(new Concurso(
                "Concurso original",
                "Órgão de teste",
                "Analista",
                "Brasília - DF",
                LocalDate.of(2027, 1, 1),
                LocalDate.of(2027, 2, 1),
                LocalDate.of(2027, 3, 1),
                ""));

        mockMvc.perform(get("/concursos/{id}/editar", concurso.getId()))
                .andExpect(status().isOk())
                .andExpect(view().name("concursos/formulario"));

        mockMvc.perform(post("/concursos/{id}/editar", concurso.getId())
                        .param("nome", "Concurso atualizado")
                        .param("orgao", "Órgão de teste")
                        .param("cargo", "Analista")
                        .param("localidade", "Brasília - DF")
                        .param("inicioInscricoes", "2027-01-01")
                        .param("fimInscricoes", "2027-02-01")
                        .param("dataProva", "2027-03-01")
                        .param("linkEdital", ""))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        assertEquals("Concurso atualizado", repository.findById(concurso.getId()).orElseThrow().getNome());

        mockMvc.perform(post("/concursos/{id}/excluir", concurso.getId()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        assertFalse(repository.existsById(concurso.getId()));
    }

    @Test
    void rejeitaConcursoQuandoProvaAconteceAntesDoFimDasInscricoes() throws Exception {
        mockMvc.perform(post("/concursos")
                        .param("nome", "Concurso de teste")
                        .param("orgao", "Órgão de teste")
                        .param("cargo", "Analista")
                        .param("localidade", "Brasília - DF")
                        .param("inicioInscricoes", "2027-01-01")
                        .param("fimInscricoes", "2027-03-01")
                        .param("dataProva", "2027-02-01")
                        .param("linkEdital", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("concursos/formulario"))
                .andExpect(content().string(containsString("a prova deve ocorrer depois das inscrições.")))
                .andExpect(content().string(containsString("value=\"2027-01-01\"")));

        assertEquals(0, repository.count());
    }
}
