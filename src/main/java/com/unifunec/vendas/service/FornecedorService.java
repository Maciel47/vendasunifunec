package com.unifunec.vendas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.repository.FornecedorRepository;
import com.unifunec.vendas.models.Fornecedor;

@Service
public class FornecedorService {
    @Autowired
    private FornecedorRepository fornecedorRepository;

    public FornecedorService(FornecedorRepository fornecedorRepository) {
        this.fornecedorRepository = fornecedorRepository;
    }

    public List<Fornecedor> list() {
        return fornecedorRepository.findAll();
    }

    public Fornecedor get(Integer id) {
        return fornecedorRepository.findById(id).orElse(null);
    }

    public void delete(Integer id) {
        fornecedorRepository.deleteById(id);
    }

    public Fornecedor save(Fornecedor fornecedor) {
        return fornecedorRepository.save(fornecedor);
    }

    public Fornecedor update(Fornecedor fornecedor, Integer id) {
        return fornecedorRepository.save(fornecedor);
    }
}