package org.example.services;

import org.example.entities.Fornecedor;
import org.example.repositories.FornecedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FornecedorService {

    private final FornecedorRepository fornecedorRepository;

    @Autowired
    public FornecedorService(FornecedorRepository fornecedorRepository) {
        this.fornecedorRepository = fornecedorRepository;
    }

    public List<Fornecedor> listarTodos() {
        return fornecedorRepository.findAll();
    }

    public Fornecedor buscarPorId(Long id) {
        return fornecedorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fornecedor nao encontrado com ID:"+ id));
    }

    public Fornecedor buscarPorCnpj(String cnpj) {
        return fornecedorRepository.findByCnpj(cnpj)
                .orElseThrow(() -> new RuntimeException("Fornecedor nao encontrado com CNPJ:"+ cnpj));
    }

    public Fornecedor atualizar(Long id, Fornecedor fornecedorAtualizado) {
        Fornecedor existente = buscarPorId(id);

        if (existente == null) {
            throw new RuntimeException("Fornecedor nao encontrado!");
        }

        existente.setRazaoSocial(fornecedorAtualizado.getRazaoSocial());
        existente.setNomeFantasia(fornecedorAtualizado.getNomeFantasia());
        existente.setInscricaoEstadual(fornecedorAtualizado.getInscricaoEstadual());
        existente.setNomeRepresentante(fornecedorAtualizado.getNomeRepresentante());
        existente.setCondicoesPagamento(fornecedorAtualizado.getCondicoesPagamento());
        existente.setPrazoMedioEntrega(fornecedorAtualizado.getPrazoMedioEntrega());
        existente.setStatus(fornecedorAtualizado.getStatus());
        existente.setObservacoes(fornecedorAtualizado.getObservacoes());

        return fornecedorRepository.save(existente);
    }


    public void deletar(Long id) {
        if (!fornecedorRepository.existsById(id)) {
            throw new RuntimeException("Fornecedor não encontrado com ID: " + id);
        }
        fornecedorRepository.deleteById(id);
    }

    public Fornecedor salvar(Fornecedor fornecedor) {
        return fornecedor;
    }
}

