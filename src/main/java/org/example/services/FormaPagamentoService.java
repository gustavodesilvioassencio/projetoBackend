package org.example.services;

import org.example.entities.FormaPagamento;
import org.example.repositories.FormaPagamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FormaPagamentoService {

    private final FormaPagamentoRepository formaPagamentoRepository;

    @Autowired
    public FormaPagamentoService(FormaPagamentoRepository formaPagamentoRepository) {
        this.formaPagamentoRepository = formaPagamentoRepository;
    }

    public List<FormaPagamento> listarTodos() {
        return formaPagamentoRepository.findAll();
    }

    public FormaPagamento buscarPorId(Long id) {
        return formaPagamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Forma de pagamento nao encontrada com ID: " + id));
    }

    public FormaPagamento buscarPorCodigo(String codigo) {
        return formaPagamentoRepository.findByCodigo(codigo)
                .orElseThrow(() -> new RuntimeException("Forma de pagamento nao encontrada com código: " + codigo));
    }

    public FormaPagamento salvar(FormaPagamento formaPagamento) {
        return formaPagamentoRepository.save(formaPagamento);
    }

    public FormaPagamento atualizar(Long id, FormaPagamento formaPagamentoAtualizado) {
        FormaPagamento existente = buscarPorId(id);

        if (existente == null) {
            throw new RuntimeException("Forma de pagamento nao encontrada!");
        }

        existente.setNome(formaPagamentoAtualizado.getNome());
        existente.setCodigo(formaPagamentoAtualizado.getCodigo());
        existente.setTipo(formaPagamentoAtualizado.getTipo());
        existente.setCategoria(formaPagamentoAtualizado.getCategoria());

        return formaPagamentoRepository.save(existente);
    }

    public void deletar(Long id) {
        if (!formaPagamentoRepository.existsById(id)) {
            throw new RuntimeException("Forma de pagamento nao encontrada com ID: " + id);
        }
        formaPagamentoRepository.deleteById(id);
    }
}
