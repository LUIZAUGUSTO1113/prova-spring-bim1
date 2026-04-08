package com.holanda.prova.controller;

import com.holanda.prova.entity.Produto;
import com.holanda.prova.service.ProdutoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    public ResponseEntity<Produto> create(@RequestBody Produto produto) {
        Produto savedProduto = produtoService.create(produto);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduto);
    }

    @GetMapping
    public ResponseEntity<List<Produto>> listAll() {
        List<Produto> produtos = produtoService.findAll();

        return ResponseEntity.ok(produtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> listById(@PathVariable Long id) {
        Optional<Produto> produto = produtoService.findById(id);

        return produto.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> update(@PathVariable Long id, @RequestBody Produto produto) {
        Optional<Produto> updatedProduto = produtoService.update(id, produto);

        return updatedProduto.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Produto> delete(@PathVariable Long id) {
        Optional<Produto> produto = produtoService.findById(id);

        if (produto.isPresent()) {
            produtoService.delete(id);
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
