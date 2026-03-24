package com.lunchflow.lunchflowbackend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "detalle_seleccion")
@Data
public class DetalleSeleccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idDetalle;

    // Relación con la selección del usuario
    @ManyToOne
    @JoinColumn(name = "id_selection", nullable = false)
    private Seleccion seleccion;

    // Relación con el plato seleccionado
    @ManyToOne
    @JoinColumn(name = "id_plato", nullable = false)
    private Plato plato;

    // Aquí usamos la codificacion del INT (1-7) que charlamos para los días
    @Column(name = "dia_semana", nullable = false)
    private Integer diaSemana;
}