package com.exemplo.contato.controller;

import com.exemplo.contato.model.Contato;
import com.exemplo.contato.service.ContatoService;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/contatos")
@Tag(name = "Contatos", description = "API de gerenciamento de contatos")
public class ContatoController {

    private final ContatoService service;
    public ContatoController(ContatoService service) { this.service = service; }

    @GetMapping
    @Operation(summary = "Listar todos os contatos")
    public List<Contato> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar contato por ID")
    public Contato buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping("/pesquisa")
    @Operation(summary = "Pesquisar contatos por nome")
    public List<Contato> pesquisar(
            @RequestParam String nome) {
        return service.pesquisarPorNome(nome);
    }

    @PostMapping
    @Operation(summary = "Criar novo contato")
    public ResponseEntity<Contato> criar(
            @Valid @RequestBody Contato contato) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.criar(contato));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar contato existente")
    public Contato atualizar(
            @PathVariable Long id,
            @Valid @RequestBody Contato contato) {
        return service.atualizar(id, contato);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar contato")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}