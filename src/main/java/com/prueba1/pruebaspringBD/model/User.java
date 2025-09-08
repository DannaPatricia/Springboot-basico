package com.prueba1.pruebaspringBD.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

// ESTE ARCHIVO ES EL MODELO, esto quiere decir que representa una entidad de una tabla de la base de datos
// tiene sus respectivos atributos (columnas) en los que ponen diferentes anotaciones para indicar detalles
// o para aplicar restricciones y asegurar que el backend no intente usar datos vacios
@Entity
@Table (name="users")
public class User {
    @Id
    // GeneratedVlaue -> Significa que el valor de esta clave se generará automáticamente al insertar la fila en la base de datos,
    // strategy -> Indica que la base de datos usa una columna auto-incremental.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    // Column -> se refiere a que ete atributo representa una columna en la bd
    // nullable -> significa que esta columna es NOT NULL en la bd
    @Column(nullable = false)
    private String username;

    @NotBlank
    @Column(nullable = false)
    private String password;
    private String role;

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
