package com.unifunec.vendas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.models.Compra;
import com.unifunec.vendas.repository.CompraRepository;

@Service
public class CompraService {
    @Autowired
    private CompraRepository compraRepository;

    public CompraService(CompraRepository compraRepository) {
        this.compraRepository = compraRepository;
    }

    public List<Compra> list() {
        return compraRepository.findAll();
    }

    public Compra get(Integer id) {
        return compraRepository.findById(id).orElse(null);
    }

    public void delete(Integer id) {
        compraRepository.deleteById(id);
    }

    public Compra save(Compra compra) {
        return compraRepository.save(compra);
    }

    public Compra update(Compra compra, Integer id) {
        return compraRepository.save(compra);
    }
}