import com.example.projetos.domain.Projeto;
import com.example.projetos.domain.Tarefa;
import com.example.projetos.service.ProjetoService;
import com.example.projetos.service.TarefaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

package com.example.projetos.controller;



@RestController
@RequestMapping("/api/projetos")
public class ProjetoController {
    private final ProjetoService projetoService;
    private final TarefaService tarefaService;

    public ProjetoController(ProjetoService projetoService, TarefaService tarefaService) {
        this.projetoService = projetoService;
        this.tarefaService = tarefaService;
    }

    @PostMapping
    public ResponseEntity<Projeto> criar(@RequestBody Projeto p) {
        Projeto salvo = projetoService.salvar(p);
        return ResponseEntity.created(URI.create("/api/projetos/" + salvo.getId())).body(salvo);
    }

    @GetMapping
    public List<Projeto> listar() { 
        return projetoService.listar(); 
    }

    @GetMapping("/{id}")
    public ResponseEntity<Projeto> detalhe(@PathVariable Long id) {
        return projetoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Projeto> atualizar(@PathVariable Long id, @RequestBody Projeto p) {
        return projetoService.atualizar(id, p)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (projetoService.deletar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{id}/tarefas")
    public ResponseEntity<List<Tarefa>> listarTarefas(@PathVariable Long id) {
        if (!projetoService.existePorId(id)) {
            return ResponseEntity.notFound().build();
        }
        List<Tarefa> tarefas = tarefaService.listarPorProjetoId(id);
        return ResponseEntity.ok(tarefas);
    }
}