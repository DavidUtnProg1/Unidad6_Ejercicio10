package com.example.Unidad6_Ejercicio10.repositories;

import org.springframework.data.repository.CrudRepository;
import com.example.Unidad6_Ejercicio10.models.Producto;

public interface ProductoRepository extends CrudRepository<Producto, Long> {
}