package com.lunchflow.lunchflowbackend.model;

import jakarta.persistence.*;
import lombok.Data; //nos ahorra escribir setters, getters, constructores, toString y mucho más

@Entity
@Table(name = "categoria")
@Data
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCategoria;

    @Column(nullable = false, length = 30)
    private String nombreCategoria;
}