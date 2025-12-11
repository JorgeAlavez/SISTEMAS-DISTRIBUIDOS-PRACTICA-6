// src/main/java/com/practica/practica6/ProductoController.java
package com.practica.practica6;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Le dice a Spring: "Este archivo atiende peticiones web"
@RequestMapping("/api/productos") // Todas las URLs de aquí empiezan con esto
public class ProductoController {

    @Autowired // "Inyéctame" el repositorio que creamos
    private ProductoRepository repositorio;

    // --- Endpoint 1: Ver TODOS los productos ---
    // HTTP GET a -> /api/productos
    @GetMapping
    public List<Producto> getAllProductos() {
        return repositorio.findAll(); // Usa el repositorio para buscar todos
    }

    // --- Endpoint 2: Crear un producto NUEVO ---
    // HTTP POST a -> /api/productos
    @PostMapping
    public Producto createProducto(@RequestBody Producto producto) {
        return repositorio.save(producto); // Usa el repositorio para guardar
    }
}