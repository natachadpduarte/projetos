package com.mentoria.backend.controller;

import com.mentoria.backend.entity.ProdutoEntity;
import com.mentoria.backend.service.ProdutoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ProdutoEntity> cadastrar(@RequestBody ProdutoEntity produto) {
        ProdutoEntity salvo = service.cadastrarProduto(produto.getNome(), produto.getPreco());
        return ResponseEntity.ok(salvo);
    }

    @GetMapping("/total")
    public ResponseEntity<BigDecimal> valorTotal() {
        return ResponseEntity.ok(service.calcularValorTotal());
    }

    @GetMapping
    public ResponseEntity<List<ProdutoEntity>> listarProdutos() {
        return ResponseEntity.ok(service.listarTodos());
    }
}
