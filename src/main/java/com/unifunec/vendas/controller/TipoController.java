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

import com.unifunec.vendas.models.Tipo;
import com.unifunec.vendas.service.TipoService;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/tipos")
public class TipoController {

    private final TipoService tipoService;

    public TipoController(TipoService tipoService) {
        this.tipoService = tipoService;
    }

    @GetMapping("")
    public List<Tipo> list() {
        return tipoService.list();
    }

    @GetMapping("/{id}")
    public Tipo get(@PathVariable Integer id) {
        return tipoService.get(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        tipoService.delete(id);
    }

    @PostMapping("")
    public Tipo post(@RequestBody Tipo tipo) {
        return tipoService.save(tipo);

    }

    @PutMapping("/{id}")
    @Transactional
    public Tipo put(@RequestBody Tipo tipo, @PathVariable Integer id) {
        return tipoService.update(tipo, id);
    }

}
