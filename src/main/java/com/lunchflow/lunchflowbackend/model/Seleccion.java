package com.lunchflow.lunchflowbackend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "seleccion")
@Data
public class Seleccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idSelection;

    // Relación con el Usuario (Legajo)
    @ManyToOne
    @JoinColumn(name = "legajo_user", nullable = false)
    private Usuario usuario;

    // Relación con el Menú Semanal
    @ManyToOne
    @JoinColumn(name = "id_menu", nullable = false)
    private MenuSemanal menu;

    @Column(name = "fecha_registro")
    private LocalDateTime fechaRegistro = LocalDateTime.now();
}