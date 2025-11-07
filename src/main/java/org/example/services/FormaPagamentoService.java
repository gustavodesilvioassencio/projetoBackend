package org.example.services;

import org.example.entities.FormaPagamento;
import org.example.repositories.FormaPagamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class FormaPagamentoService {

    private final FormaPagamentoRepository formaPagamentoRepository;

    @Autowired
    public FormaPagamentoService(FormaPagamentoRepository formaPagamentoRepository) {
        this.formaPagamentoRepository = formaPagamentoRepository;
    }

    @Transactional(readOnly = true)
    public List<FormaPagamento> listarTodos() {
        return formaPagamentoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public FormaPagamento buscarPorId(Long id) {
        return formaPagamentoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Forma de pagamento não encontrada para o ID " + id));
    }

    public FormaPagamento criar(FormaPagamento formaPagamento) {
        formaPagamento.setId(null);
        return formaPagamentoRepository.save(formaPagamento);
    }

    public FormaPagamento atualizar(Long id, FormaPagamento formaPagamentoAtualizado) {
        FormaPagamento existente = buscarPorId(id);
        existente.atualizarDados(formaPagamentoAtualizado);
        return formaPagamentoRepository.save(existente);
    }

    public void deletar(Long id) {
        FormaPagamento existente = buscarPorId(id);
        formaPagamentoRepository.delete(existente);
    }
}
