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

import com.unifunec.vendas.models.Fornecedor;
import com.unifunec.vendas.service.FornecedorService;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/fornecedores")
public class FornecedorController {

    private final FornecedorService fornecedorService;

    public FornecedorController(FornecedorService fornecedorService) {
        this.fornecedorService = fornecedorService;
    }

    @GetMapping("")
    public List<Fornecedor> list() {
        return fornecedorService.list();
    }

    @GetMapping("/{id}")
    public Fornecedor get(@PathVariable Integer id) {
        return fornecedorService.get(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        fornecedorService.delete(id);
    }

    @PostMapping("")
    public Fornecedor post(@RequestBody Fornecedor fornecedor) {
        return fornecedorService.save(fornecedor);

    }

    @PutMapping("/{id}")
    @Transactional
    public Fornecedor put(@RequestBody Fornecedor fornecedor, @PathVariable Integer id) {
        return fornecedorService.update(fornecedor, id);
    }

}
