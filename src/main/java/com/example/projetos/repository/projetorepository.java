import com.example.projetos.domain.Projeto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

package com.example.projetos.repository;


public interface ProjetoRepository extends JpaRepository<Projeto, Long> {
    List<Projeto> findByStatus(String status);
}