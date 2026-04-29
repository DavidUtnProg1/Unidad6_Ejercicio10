package com.example.Unidad6_Ejercicio10.controllers;

import com.example.Unidad6_Ejercicio10.models.Producto;
import com.example.Unidad6_Ejercicio10.repositories.ProductoRepository;

import org.springframework.web.bind.annotation.*;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/productos")
@AllArgsConstructor
public class ProductoController {

    private final ProductoRepository repository;

    @PostMapping
    public Producto save(@RequestBody Producto producto) {
        return repository.save(producto);
    }

    @GetMapping
    public Iterable<Producto> findAll() {
        return repository.findAll();
    }
}
