import com.example.projetos.domain.Tarefa;
import com.example.projetos.repository.TarefaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

package com.example.projetos.service;


@Service
public class TarefaService {
    private final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public Tarefa salvar(Tarefa t) {
        return tarefaRepository.save(t);
    }

    public List<Tarefa> listar() {
        return tarefaRepository.findAll();
    }

    public Optional<Tarefa> buscarPorId(Long id) {
        return tarefaRepository.findById(id);
    }

    public List<Tarefa> porProjeto(Long projetoId) {
        return tarefaRepository.findByProjetoId(projetoId);
    }
}