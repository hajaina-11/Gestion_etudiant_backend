package com.etablissement.backetudiant.controller;

import com.etablissement.backetudiant.model.Filiere;
import com.etablissement.backetudiant.service.FiliereService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/filieres")
public class FiliereController {
    private final FiliereService filiereService;

    public FiliereController(FiliereService filiereService) {
        this.filiereService = filiereService;
    }

    // Créer une nouvelle filière
    @PostMapping
    public Filiere createFiliere(@RequestBody Filiere filiere) {
        return filiereService.saveFiliere(filiere);
    }

    // Récupérer toutes les filières
    @GetMapping
    public List<Filiere> getAllFilieres() {
        return filiereService.findAllFilieres();
    }

    // Récupérer une filière par son code
    @GetMapping("/{codeFiliere}")
    public ResponseEntity<Filiere> getFiliereById(@PathVariable String codeFiliere) {
        return filiereService.findFiliereById(codeFiliere)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Mettre à jour une filière
    @PutMapping("/{codeFiliere}")
    public ResponseEntity<Filiere> updateFiliere(@PathVariable String codeFiliere, @RequestBody Filiere filiere) {
        return filiereService.updateFiliere(codeFiliere, filiere)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Supprimer une filière
    @DeleteMapping("/{codeFiliere}")
    public ResponseEntity<Void> deleteFiliere(@PathVariable String codeFiliere) {
        filiereService.deleteFiliere(codeFiliere);
        return ResponseEntity.noContent().build();
    }
}