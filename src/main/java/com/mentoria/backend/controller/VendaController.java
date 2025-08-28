package com.mentoria.backend.controller;

import com.mentoria.backend.entity.VendaEntity;
import com.mentoria.backend.model.dto.VendaDTO;
import com.mentoria.backend.service.VendaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vendas")
public class VendaController {

    private final VendaService service;

    public VendaController(VendaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<VendaEntity> registrar(@RequestBody VendaDTO dto) {
        VendaEntity venda = service.registrarVenda(dto);
        return ResponseEntity.ok(venda);
    }

    @GetMapping
    public ResponseEntity<List<VendaEntity>> listar() {
        return ResponseEntity.ok(service.listarVendas());
    }
}
