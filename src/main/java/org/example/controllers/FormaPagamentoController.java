package org.example.controllers;

import jakarta.validation.Valid;
import org.example.entities.FormaPagamento;
import org.example.services.FormaPagamentoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("formas-pagamento")
public class FormaPagamentoController {

    private final FormaPagamentoService formaPagamentoService;

    public FormaPagamentoController(FormaPagamentoService formaPagamentoService) {
        this.formaPagamentoService = formaPagamentoService;
    }

    @GetMapping
    public ResponseEntity<List<FormaPagamento>> listarTodos() {
        return ResponseEntity.ok(formaPagamentoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FormaPagamento> buscarPorId(@PathVariable("id") Long id) {
        return ResponseEntity.ok(formaPagamentoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<FormaPagamento> criar(@Valid @RequestBody FormaPagamento formaPagamento) {
        FormaPagamento criado = formaPagamentoService.criar(formaPagamento);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(criado.getId())
                .toUri();
        return ResponseEntity.created(location).body(criado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FormaPagamento> atualizar(@PathVariable("id") Long id,
                                                     @Valid @RequestBody FormaPagamento formaPagamentoAtualizado) {
        return ResponseEntity.ok(formaPagamentoService.atualizar(id, formaPagamentoAtualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable("id") Long id) {
        formaPagamentoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}