package com.unifunec.vendas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.models.Marca;
import com.unifunec.vendas.repository.MarcaRepository;

@Service
public class MarcaService {
    @Autowired
    private MarcaRepository marcaRepository;

    public MarcaService(MarcaRepository marcaRepository) {
        this.marcaRepository = marcaRepository;
    }

    public List<Marca> list() {
        return marcaRepository.findAll();
    }

    public Marca get(Integer id) {
        return marcaRepository.findById(id).orElse(null);
    }

    public void delete(Integer id) {
        marcaRepository.deleteById(id);
    }

    public Marca save(Marca marca) {
        return marcaRepository.save(marca);
    }

    public Marca update(Marca marca, Integer id) {
        return marcaRepository.save(marca);
    }
}