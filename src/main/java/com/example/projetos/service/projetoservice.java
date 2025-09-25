import com.example.projetos.domain.Projeto;
import com.example.projetos.repository.ProjetoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

package com.example.projetos.service;


@Service
public class ProjetoService {
    private final ProjetoRepository projetoRepository;

    public ProjetoService(ProjetoRepository projetoRepository) {
        this.projetoRepository = projetoRepository;
    }

    public Projeto salvar(Projeto p) {
        return projetoRepository.save(p);
    }

    public List<Projeto> listar() {
        return projetoRepository.findAll();
    }

    public Optional<Projeto> buscarPorId(Long id) {
        return projetoRepository.findById(id);
    }

    public void deletar(Long id) {
        projetoRepository.deleteById(id);
    }
}