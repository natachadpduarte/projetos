package com.mentoria.backend.service;

import com.mentoria.backend.entity.ProdutoEntity;
import com.mentoria.backend.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProdutoService {
    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public ProdutoEntity cadastrarProduto(String nome, BigDecimal preco) {
        ProdutoEntity produto = new ProdutoEntity();
        produto.setNome(nome);
        produto.setPreco(preco);
        return repository.save(produto);
    }

    public BigDecimal calcularValorTotal() {
        return repository.findAll().stream()
                .map(ProdutoEntity::getPreco)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public List<ProdutoEntity> listarTodos() {
        return repository.findAll();
    }
}
