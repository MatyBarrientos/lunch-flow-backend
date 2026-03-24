package com.lunchflow.lunchflowbackend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "usuario")
@Data // va a generar los setters y gettes automaticamente
public class Usuario {

    @Id
    @Column(name = "legajo_user", length = 20)
    private String legajoUser;

    @Column(name = "nombre_user", length = 50, nullable = false)
    private String nombreUser;

    @Column(name = "apellido_user", length = 50, nullable = false)
    private String apellidoUser;

    @Column(name = "dni_user", length = 15, unique = true, nullable = false)
    private String dniUser;

    @Column(name = "mail_user", length = 50, unique = true, nullable = false)
    private String mailUser;

    @Column(name = "pass_user", length = 64, nullable = false)
    private String passUser;

    @Column(name = "admin_user")
    private boolean adminUser = false;

    @Column(name = "activo_user")
    private boolean activoUser = true;
}