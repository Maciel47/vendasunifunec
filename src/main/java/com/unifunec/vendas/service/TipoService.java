package com.unifunec.vendas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.models.Tipo;
import com.unifunec.vendas.repository.TipoRepository;

@Service
public class TipoService {
    @Autowired
    private TipoRepository tipoRepository;

    public TipoService(TipoRepository tipoRepository) {
        this.tipoRepository = tipoRepository;
    }

    public List<Tipo> list() {
        return tipoRepository.findAll();
    }

    public Tipo get(Integer id) {
        return tipoRepository.findById(id).orElse(null);
    }

    public void delete(Integer id) {
        tipoRepository.deleteById(id);
    }

    public Tipo save(Tipo tipo) {
        return tipoRepository.save(tipo);
    }

    public Tipo update(Tipo tipo, Integer id) {
        return tipoRepository.save(tipo);
    }
}