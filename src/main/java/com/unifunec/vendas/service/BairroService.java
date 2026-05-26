package com.unifunec.vendas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.models.Bairro;
import com.unifunec.vendas.repository.BairroRepository;

@Service
public class BairroService {
    @Autowired
    private BairroRepository bairroRepository;    

    public Bairro salvar(Bairro bairro) {
        return bairroRepository.save(bairro);
    }

    public List<Bairro> listarTodos() {
        return bairroRepository.findAll();
    }
}