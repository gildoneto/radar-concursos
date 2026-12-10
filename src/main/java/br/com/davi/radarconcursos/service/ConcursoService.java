package br.com.davi.radarconcursos.service;

import br.com.davi.radarconcursos.model.Concurso;
import br.com.davi.radarconcursos.repository.ConcursoRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ConcursoService {

    private final ConcursoRepository repository;

    public ConcursoService(ConcursoRepository repository) {
        this.repository = repository;
    }

    public List<Concurso> listarTodos() {
        return repository.findAllByOrderByDataProvaAsc();
    }

    public Concurso buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Concurso não encontrado."));
    }

    public Concurso salvar(Concurso concurso) {
        return repository.save(concurso);
    }

    public void excluir(Long id) {
        repository.delete(buscarPorId(id));
    }
}
