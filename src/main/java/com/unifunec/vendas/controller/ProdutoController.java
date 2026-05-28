package com.unifunec.vendas.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unifunec.vendas.models.Produto;
import com.unifunec.vendas.service.ProdutoService;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping("")
    public List<Produto> list() {
        return produtoService.list();
    }

    @GetMapping("/{id}")
    public Produto get(@PathVariable Integer id) {
        return produtoService.get(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        produtoService.delete(id);
    }

    @PostMapping("")
    public Produto post(@RequestBody Produto produto) {
        return produtoService.save(produto);

    }

    @PutMapping("/{id}")
    @Transactional
    public Produto put(@RequestBody Produto produto, @PathVariable Integer id) {
        return produtoService.update(produto, id);
    }

}
