// src/main/java/com/practica/practica6/Producto.java
package com.practica.practica6;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // Le dice a JPA: "Esto es una tabla en la base de datos"
public class Producto {

    @Id // Esta es la llave primaria (ID)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Se auto-incrementa (1, 2, 3...)
    private Long id;
    
    private String nombre;
    private double precio;
    private int stock;

    // --- Constructor Vacío ---
// (Necesario para que Jackson/JPA puedan crear el objeto)
public Producto() {
}

    // --- Getters y Setters ---
    // (Java los necesita para funcionar)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}