// src/main/java/com/practica/practica6/ProductoRepository.java
package com.practica.practica6;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Le dice a Spring: "Este es un repositorio"
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // ¡No necesitas escribir nada más!
    // Spring automáticamente nos da los métodos:
    // save() (para guardar)
    // findById() (para buscar por ID)
    // findAll() (para buscar todos)
    // deleteById() (para borrar)
}
