package com.lunchflow.lunchflowbackend.controller;

import com.lunchflow.lunchflowbackend.model.Plato;
import com.lunchflow.lunchflowbackend.repository.PlatoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/platos")
public class PlatoController {

    @Autowired
    private PlatoRepository platoRepository;

    @GetMapping
    public List<Plato> listarPlatos() {
        return platoRepository.findAll();
    }
}