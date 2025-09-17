package com.etablissement.backetudiant.controller;

import com.etablissement.backetudiant.model.FiliereMatiere;
import com.etablissement.backetudiant.model.Matiere;
import com.etablissement.backetudiant.service.FiliereMatiereService;
import com.etablissement.backetudiant.service.MatiereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/matieres")
public class MatiereController {

    @Autowired
    private FiliereMatiereService filiereMatiereService;
    private final MatiereService matiereService;

    public MatiereController(MatiereService matiereService) {
        this.matiereService = matiereService;
    }

    @PostMapping
    public Matiere createMatiere(@RequestBody Matiere matiere) {
        return matiereService.saveMatiere(matiere);
    }

    @GetMapping
    public List<Matiere> getAllMatieres() {
        return matiereService.findAllMatieres();
    }

    @GetMapping("/{codeMatiere}")
    public ResponseEntity<Matiere> getMatiereById(@PathVariable String codeMatiere) {
        return matiereService.findMatiereById(codeMatiere)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{codeMatiere}")
    public ResponseEntity<Matiere> updateMatiere(@PathVariable String codeMatiere, @RequestBody Matiere matiere) {
        return matiereService.updateMatiere(codeMatiere, matiere)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{codeMatiere}")
    public ResponseEntity<Void> deleteMatiere(@PathVariable String codeMatiere) {
        matiereService.deleteMatiere(codeMatiere);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{codeMatiere}/filieres")
    public FiliereMatiere addFiliereMatiere(@PathVariable String codeMatiere, @RequestBody Map<String, Object> payload) {
        String codeFiliere = (String) payload.get("codeFiliere");
        String niveau = (String) payload.get("niveau");
        String semestre = (String) payload.get("semestre");
        Integer poidMatiere = Integer.valueOf(payload.get("poidMatiere").toString());
        return matiereService.addFiliereMatiere(codeFiliere, codeMatiere, niveau, semestre, poidMatiere);
    }

    @GetMapping("/{codeMatiere}/filieres")
    public List<FiliereMatiere> getFiliereMatieres(@PathVariable String codeMatiere) {
        return matiereService.findFiliereMatieresByMatiere(codeMatiere);
    }

    @DeleteMapping("/{codeMatiere}/filieres/{codeFiliere}/{niveau}/{semestre}")
    public ResponseEntity<Void> deleteFiliereMatiere(@PathVariable String codeMatiere, @PathVariable String codeFiliere, @PathVariable String niveau, @PathVariable String semestre) {
        matiereService.deleteFiliereMatiere(codeFiliere, codeMatiere, niveau, semestre);
        return ResponseEntity.noContent().build();
    }




}