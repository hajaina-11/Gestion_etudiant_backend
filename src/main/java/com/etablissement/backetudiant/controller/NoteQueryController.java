package com.etablissement.backetudiant.controller;

import com.etablissement.backetudiant.service.EvaluationQueryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notes")
@CrossOrigin(origins = "*")
public class NoteQueryController {

    private final EvaluationQueryService evaluationQueryService;

    public NoteQueryController(EvaluationQueryService evaluationQueryService) {
        this.evaluationQueryService = evaluationQueryService;
    }

    /**
     * Lister les évaluations d'une filière pour une année donnée.
     * Exemple: GET /api/notes/filiere/INFO/2024-2025?niveau=L2&semestre=S2
     */
    @GetMapping("/filiere/{codeFiliere}/{annee}")
    public ResponseEntity<List<Map<String, Object>>> listByFiliereAndAnnee(
            @PathVariable String codeFiliere,
            @PathVariable("annee") String annee,
            @RequestParam(required = false) String niveau,
            @RequestParam(required = false) String semestre) {

        List<Map<String, Object>> rows =
                evaluationQueryService.getEvaluationsByFiliereAndAnnee(codeFiliere, annee, niveau, semestre);
        return ResponseEntity.ok(rows);
    }
}
