package com.etablissement.backetudiant.controller;

import com.etablissement.backetudiant.service.EtudiantService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final EtudiantService etudiantService;

    public DashboardController(EtudiantService etudiantService) {
        this.etudiantService = etudiantService;
    }

    @GetMapping("/effectif-niveau")
    public List<Map<String, Object>> getEffectifParNiveau() {
        return etudiantService.getEffectifParNiveau();
    }

    @GetMapping("/effectif-niveau-filiere")
    public List<Map<String, Object>> getEffectifParNiveauEtFiliere() {
        return etudiantService.getEffectifParNiveauEtFiliere();
    }
}

