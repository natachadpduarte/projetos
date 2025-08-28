package com.mentoria.backend.controller;

import com.mentoria.backend.entity.ClienteEntity;
import com.mentoria.backend.service.ClienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ClienteEntity> cadastrar(@RequestBody ClienteEntity cliente) {
        ClienteEntity salvo = service.cadastrarCliente(cliente.getNome(), cliente.getEmail());
        return ResponseEntity.ok(salvo);
    }

    @GetMapping
    public ResponseEntity<List<ClienteEntity>> listar() {
        return ResponseEntity.ok(service.listarClientes());
    }
}
