package com.lunchflow.lunchflowbackend.controller;

import com.lunchflow.lunchflowbackend.model.MenuSemanal;
import com.lunchflow.lunchflowbackend.repository.MenuSemanalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/menus")
public class MenuController {

    @Autowired
    private MenuSemanalRepository menuRepository;

    @GetMapping
    public List<MenuSemanal> obtenerMenus() {
        return menuRepository.findAll();
    }
}