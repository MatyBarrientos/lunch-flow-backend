package com.lunchflow.lunchflowbackend.repository;

import com.lunchflow.lunchflowbackend.model.DetalleSeleccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleSeleccionRepository extends JpaRepository<DetalleSeleccion, Integer> {

}