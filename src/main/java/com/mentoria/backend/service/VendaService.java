package com.mentoria.backend.service;

import com.mentoria.backend.entity.ClienteEntity;
import com.mentoria.backend.entity.ProdutoEntity;
import com.mentoria.backend.entity.VendaEntity;
import com.mentoria.backend.model.dto.VendaDTO;
import com.mentoria.backend.repository.ClienteRepository;
import com.mentoria.backend.repository.ProdutoRepository;
import com.mentoria.backend.repository.VendaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class VendaService {

    private final VendaRepository vendaRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public VendaService(VendaRepository vendaRepository,
                        ClienteRepository clienteRepository,
                        ProdutoRepository produtoRepository) {
        this.vendaRepository = vendaRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    public VendaEntity registrarVenda(VendaDTO dto) {
        ClienteEntity cliente = clienteRepository.findById(dto.clienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        List<ProdutoEntity> produtos = produtoRepository.findAllById(dto.produtosIds());

        BigDecimal total = produtos.stream()
                .map(ProdutoEntity::getPreco)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        VendaEntity venda = new VendaEntity();
        venda.setCliente(cliente);
        venda.setProdutos(produtos);
        venda.setValorTotal(total);

        return vendaRepository.save(venda);
    }

    public List<VendaEntity> listarVendas() {
        return vendaRepository.findAll();
    }
}
