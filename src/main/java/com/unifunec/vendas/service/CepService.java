package com.unifunec.vendas.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.models.Cep;
import com.unifunec.vendas.repository.CepRepository;

@Service
public class CepService {
    @Autowired
    private CepRepository cepRepository;

    public Cep salvar(Cep cep) {
        return cepRepository.save(cep);
    }
}