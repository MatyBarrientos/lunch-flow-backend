package com.lunchflow.lunchflowbackend.repository;

import com.lunchflow.lunchflowbackend.model.MenuSemanal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MenuSemanalRepository extends JpaRepository<MenuSemanal, Integer> {

}