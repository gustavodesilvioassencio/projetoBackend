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

    public Produto salvar(Produto produto) {
        return produtoRepository.save(produto);
    }

    public Produto atualizar(Long id, Produto produtoAtualizado) {
        Produto existente = buscarPorId(id);

        if (existente == null) {
            throw new RuntimeException("Produto não encontrado!");
        }

        existente.setUnidade(produtoAtualizado.getUnidade());
        existente.setFerramenta(produtoAtualizado.getFerramenta());
        existente.setMetros(produtoAtualizado.getMetros());
        existente.setCentimetros(produtoAtualizado.getCentimetros());
        existente.setLitro(produtoAtualizado.getLitro());
        existente.setQuilograma(produtoAtualizado.getQuilograma());
        existente.setGrama(produtoAtualizado.getGrama());
        existente.setPacote(produtoAtualizado.getPacote());
        existente.setRolo(produtoAtualizado.getRolo());

        return produtoRepository.save(existente);
    }
}
