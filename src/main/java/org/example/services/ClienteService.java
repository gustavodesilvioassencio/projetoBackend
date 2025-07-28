package org.example.services;

import org.example.entities.Cliente;
import org.example.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    // Lista todos os clientes
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        Optional<Cliente> cliente = clienteRepository.findById(id);
        if (cliente.isPresent()) {
            return cliente.get();
        } else {
            throw new RuntimeException("Cliente com ID " + id + " nao foi encontrado.");
        }
    }
    public Cliente buscarPorCpf(String cpf) {
        return clienteRepository.findByCpf(cpf)
                .orElseThrow(() -> new RuntimeException("Cliente com CPF " + cpf + " nao encontrado."));
    }
    public Cliente buscarPorEmail(String email) {
        return clienteRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Cliente com email " + email + " nao encontrado."));
    }

    public Cliente salvar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public Cliente atualizar(Long id, Cliente novoCliente) {
        Cliente clienteExistente = buscarPorId(id);

        if (clienteExistente == null) {
            throw new RuntimeException("Cliente nao encontrado!");
        }

        clienteExistente.setNome(novoCliente.getNome());
        clienteExistente.setCpf(novoCliente.getCpf());
        clienteExistente.setEmail(novoCliente.getEmail());
        clienteExistente.setTelefone(novoCliente.getTelefone());
        clienteExistente.setEndereco(novoCliente.getEndereco());

        return clienteRepository.save(clienteExistente);
    }
    public void deletar(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new RuntimeException("Nao existe cliente com o ID: " + id);
        }
        clienteRepository.deleteById(id);
    }
}