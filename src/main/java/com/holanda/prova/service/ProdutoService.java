package com.holanda.prova.service;

import com.holanda.prova.entity.Produto;
import com.holanda.prova.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto create(Produto produto) {
        return produtoRepository.save(produto);
    }

    public List<Produto> findAll() {
        return produtoRepository.findAll();
    }

    public Optional<Produto> findById(Long id) {
        return produtoRepository.findById(id);
    }

    public Optional<Produto> update(Long id, Produto produto) {
        return produtoRepository.findById(id).map(produtoExistente -> {
           produtoExistente.setNome(produto.getNome());
           produtoExistente.setDescricao(produto.getDescricao());
           produtoExistente.setPreco(produto.getPreco());
           produtoExistente.setStatus(produto.getStatus());

           return produtoRepository.save(produtoExistente);
        });
    }

    public void delete(Long id) {
        produtoRepository.deleteById(id);
    }
}
