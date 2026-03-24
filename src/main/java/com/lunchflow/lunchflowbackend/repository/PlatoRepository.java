package com.lunchflow.lunchflowbackend.repository;

import com.lunchflow.lunchflowbackend.model.Plato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlatoRepository extends JpaRepository<Plato, Integer> {
    // Aquí usamos Integer porque el ID del plato es un INT.
    // (ojo con los casteos porque me volví loco recien entre un Long y un INT)
}