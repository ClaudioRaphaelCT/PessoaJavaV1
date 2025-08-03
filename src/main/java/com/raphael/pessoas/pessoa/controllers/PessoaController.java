package com.raphael.pessoas.pessoa.controllers;

import com.raphael.pessoas.pessoa.dto.GlobalPessoaResponse;
import com.raphael.pessoas.pessoa.dto.PessoaRequest;
import com.raphael.pessoas.pessoa.dto.PessoaResponse;
import com.raphael.pessoas.pessoa.service.PessoaService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("v1/pessoa")
@AllArgsConstructor
public class PessoaController {

    private final PessoaService service;

    @PostMapping
    public ResponseEntity<GlobalPessoaResponse<PessoaResponse>> inserir(@RequestBody PessoaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.inserir(request));
    }

    @GetMapping
    public ResponseEntity<GlobalPessoaResponse<List<PessoaResponse>>> buscarTodos() {
        return ResponseEntity.ok().body(service.buscarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GlobalPessoaResponse<PessoaResponse>> buscarPorId(@PathVariable("id") Long id) {
        return ResponseEntity.ok().body(service.buscarId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GlobalPessoaResponse<Void>> excluirId(@PathVariable("id") Long id) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(service.excluirId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GlobalPessoaResponse<Void>> atualizarId(
            @PathVariable("id") Long id, @Valid @RequestBody PessoaRequest request) {
        return ResponseEntity.ok().body(service.atualizar(id, request));
    }
}
