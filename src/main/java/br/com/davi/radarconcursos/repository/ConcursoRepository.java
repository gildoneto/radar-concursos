package br.com.davi.radarconcursos.repository;

import br.com.davi.radarconcursos.model.Concurso;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConcursoRepository extends JpaRepository<Concurso, Long> {

    List<Concurso> findAllByOrderByDataProvaAsc();
}
