package com.mentoria.backend.model.dto;

import java.math.BigDecimal;
import java.util.List;

public record VendaDTO(
        Long id,
        Long clienteId,
        List<Long> produtosIds,
        BigDecimal valorTotal
){}
