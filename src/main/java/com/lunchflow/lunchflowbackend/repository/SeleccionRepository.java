package com.lunchflow.lunchflowbackend.repository;

import com.lunchflow.lunchflowbackend.model.Seleccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SeleccionRepository extends JpaRepository<Seleccion, Integer> {

}