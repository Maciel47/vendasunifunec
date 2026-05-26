package com.unifunec.vendas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unifunec.vendas.models.Bairro;
import com.unifunec.vendas.models.Cep;
import com.unifunec.vendas.service.CepService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/cep")
public class CepController  {
    
    @Autowired
    private CepService service;

    @PostMapping
    public ResponseEntity<Cep> adicionar(@RequestBody Cep cep) {
    return ResponseEntity.ok(service.salvar(cep));
    }
    
}
