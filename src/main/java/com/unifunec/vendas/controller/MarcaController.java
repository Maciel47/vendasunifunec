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

import com.unifunec.vendas.models.Marca;
import com.unifunec.vendas.service.MarcaService;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/marcas")
public class MarcaController {

    private final MarcaService marcaService;

    public MarcaController(MarcaService marcaService) {
        this.marcaService = marcaService;
    }

    @GetMapping("")
    public List<Marca> list() {
        return marcaService.list();
    }

    @GetMapping("/{id}")
    public Marca get(@PathVariable Integer id) {
        return marcaService.get(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        marcaService.delete(id);
    }

    @PostMapping("")
    public Marca post(@RequestBody Marca marca) {
        return marcaService.save(marca);

    }

    @PutMapping("/{id}")
    @Transactional
    public Marca put(@RequestBody Marca marca, @PathVariable Integer id) {
        return marcaService.update(marca, id);
    }

}
