package com.lenilsonduarte.tarefasapi.controller;

import com.lenilsonduarte.tarefasapi.model.Tarefa;
import com.lenilsonduarte.tarefasapi.repository.TarefaRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tarefas")
public class TarefaController {

    private final TarefaRepository repository;

    public TarefaController(TarefaRepository repository) {
        this.repository = repository;
    }

    // Teste 1 — Criar (201 Created)
    @PostMapping
    public ResponseEntity<Tarefa> criar(@Valid @RequestBody Tarefa dto) {
        Tarefa salvo = repository.save(dto);
        return ResponseEntity
                .created(URI.create("/api/v1/tarefas/" + salvo.getId()))
                .body(salvo);
    }

    // Teste 2 — Listar todas (200 OK)
    @GetMapping
    public List<Tarefa> listarTodas() {
        return repository.findAll();
    }

    // Buscar por id (200 OK / 404)
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Teste 3 — Atualizar (200 OK / 404)
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizar(@PathVariable Long id, @Valid @RequestBody Tarefa dto) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setNome(dto.getNome());
                    existing.setDataEntrega(dto.getDataEntrega());
                    existing.setResponsavel(dto.getResponsavel());
                    Tarefa atualizado = repository.save(existing);
                    return ResponseEntity.ok(atualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Teste 4 — Remover (204 No Content / 404)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        return repository.findById(id)
                .map(existing -> {
                    repository.deleteById(id);
                    return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
