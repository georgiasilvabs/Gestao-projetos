import com.example.projetos.domain.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

package com.example.projetos.repository;


public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    List<Tarefa> findByProjetoId(Long projetoId);
}