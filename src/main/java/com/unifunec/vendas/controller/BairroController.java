package com.unifunec.vendas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unifunec.vendas.models.Bairro;
import com.unifunec.vendas.service.BairroService;


@RestController
@RequestMapping("/bairro")    
public class BairroController {

    @Autowired
    private BairroService service;

    @PostMapping
    public ResponseEntity<Bairro> adicionar(@RequestBody Bairro bairro) {
        return ResponseEntity.ok(service.salvar(bairro));
    }

    @GetMapping
    public List<Bairro> listar() {
        return service.listarTodos();
    }
}

