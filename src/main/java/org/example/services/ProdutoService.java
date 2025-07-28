package org.example.services;

import org.example.entities.Produto;
import org.example.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    @Autowired
    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado com ID: " + id));
    }

    public Produto buscarPorSku(String sku) {
        return produtoRepository.findBySku(sku)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado com SKU: " + sku));
    }

    public Produto salvar(Produto produto) {
        return produtoRepository.save(produto);
    }

    public Produto atualizar(Long id, Produto produtoAtualizado) {
        Produto existente = buscarPorId(id);

        if (existente == null) {
            throw new RuntimeException("Produto não encontrado!");
        }

        existente.setSku(produtoAtualizado.getSku());
        existente.setCategoria(produtoAtualizado.getCategoria());
        existente.setMarca(produtoAtualizado.getMarca());
        existente.setModelo(produtoAtualizado.getModelo());
        existente.setUnidadeMedida(produtoAtualizado.getUnidadeMedida());

        return produtoRepository.save(existente);
    }
    public void deletar(Long id) {
        if (!produtoRepository.existsById(id)) {
            throw new RuntimeException("Produto não encontrado com ID: " + id);
        }
        produtoRepository.deleteById(id);
    }
}
