package com.unifunec.vendas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.models.Produto;
import com.unifunec.vendas.repository.ProdutoRepository;

@Service
public class ProdutoService {
    @Autowired
    private ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public List<Produto> list() {
        return produtoRepository.findAll();
    }

    public Produto get(Integer id) {
        return produtoRepository.findById(id).orElse(null);
    }

    public void delete(Integer id) {
        produtoRepository.deleteById(id);
    }

    public Produto save(Produto produto) {
        return produtoRepository.save(produto);
    }

    public Produto update(Produto produto, Integer id) {
        return produtoRepository.save(produto);
    }
}