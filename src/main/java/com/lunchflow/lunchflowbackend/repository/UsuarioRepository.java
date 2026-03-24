package com.lunchflow.lunchflowbackend.repository;

import com.lunchflow.lunchflowbackend.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, String> {
    // El "String" es porque el ID (legajo) es un String.
}