package com.lunchflow.lunchflowbackend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "plato")
@Data
public class Plato {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPlato;

    @Column(nullable = false, length = 50)
    private String nombrePlato;

    @Column(columnDefinition = "TEXT")
    private String descripcionPlato;

    private boolean activoPlato = true;

    // Relación con Categoría
    @ManyToOne
    @JoinColumn(name = "id_categoria")
    private Categoria categoria;

    // Relación con el Menú de la semana
    @ManyToOne
    @JoinColumn(name = "id_menu_vigente")
    private MenuSemanal menuVigente;
}