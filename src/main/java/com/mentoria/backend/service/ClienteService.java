package com.mentoria.backend.service;

import com.mentoria.backend.entity.ClienteEntity;
import com.mentoria.backend.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public ClienteEntity cadastrarCliente(String nome, String email) {
        ClienteEntity cliente = new ClienteEntity();
        cliente.setNome(nome);
        cliente.setEmail(email);
        return repository.save(cliente);
    }

    public List<ClienteEntity> listarClientes() {
        return repository.findAll();
    }
}
