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

import com.unifunec.vendas.models.Compra;
import com.unifunec.vendas.service.CompraService;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/compras")
public class CompraController {

    private final CompraService compraService;

    public CompraController(CompraService compraService) {
        this.compraService = compraService;
    }

    @GetMapping("")
    public List<Compra> list() {
        return compraService.list();
    }

    @GetMapping("/{id}")
    public Compra get(@PathVariable Integer id) {
        return compraService.get(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        compraService.delete(id);
    }

    @PostMapping("")
    public Compra post(@RequestBody Compra compra) {
        return compraService.save(compra);

    }

    @PutMapping("/{id}")
    @Transactional
    public Compra put(@RequestBody Compra compra, @PathVariable Integer id) {
        return compraService.update(compra, id);
    }

}
