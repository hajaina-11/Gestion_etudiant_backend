package com.etablissement.backetudiant.controller;

import com.etablissement.backetudiant.model.*;
import com.etablissement.backetudiant.service.EvaluationService;
import com.etablissement.backetudiant.service.RegleAggregationService;
import com.etablissement.backetudiant.service.ResultatAnnuelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@CrossOrigin(origins = "*")
public class NoteController {

    private final EvaluationService evaluationService;
    private final RegleAggregationService regleService;
    private final ResultatAnnuelService resultatService;



    public NoteController(EvaluationService evaluationService,
                          RegleAggregationService regleService,
                          ResultatAnnuelService resultatService) {
        this.evaluationService = evaluationService;
        this.regleService = regleService;
        this.resultatService = resultatService;
    }

    // Ajouter ou mettre à jour une évaluation
    @PostMapping("/evaluation")
    public ResponseEntity<Evaluation> saveEvaluation(@RequestBody Evaluation evaluation) {
        Evaluation saved = evaluationService.saveEvaluation(evaluation);
        return ResponseEntity.ok(saved);
    }

    // Ajouter ou mettre à jour une règle d'agrégation
    @PostMapping("/regle")
    public ResponseEntity<RegleAggregation> saveRegle(@RequestBody RegleAggregation regle) {
        RegleAggregation saved = regleService.saveOrUpdate(regle);
        return ResponseEntity.ok(saved);
    }
    @GetMapping("/regle/all")
    public ResponseEntity<List<RegleAggregation>> getAllRegles() {
        return ResponseEntity.ok(regleService.getAllRegles());
    }


    @PutMapping("/update")
    public ResponseEntity<Evaluation> updateNote(
            @RequestParam String matricule,
            @RequestParam String codeMatiere,
            @RequestParam String niveau,
            @RequestParam String semestre,
            @RequestParam String annee,
            @RequestParam TypeEval typeEval,
            @RequestParam Double note) {

        Evaluation updated = evaluationService.updateNote(matricule, codeMatiere, niveau, semestre, annee, typeEval, note);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteEvaluation(
            @RequestParam String matricule,
            @RequestParam String codeMatiere,
            @RequestParam String niveau,
            @RequestParam String semestre,
            @RequestParam String annee,
            @RequestParam TypeEval typeEval) {

        evaluationService.deleteEvaluation(matricule, codeMatiere, niveau, semestre, annee, typeEval);
        return ResponseEntity.ok("Évaluation supprimée avec succès");
    }


    // Ajouter ou mettre à jour un résultat annuel
    @PostMapping("/resultat")
    public ResponseEntity<ResultatAnnuel> saveResultat(@RequestBody ResultatAnnuel resultat) {
        ResultatAnnuel saved = resultatService.saveOrUpdate(resultat);
        return ResponseEntity.ok(saved);
    }

    // Récupérer toutes les évaluations d'un étudiant pour une année
    @GetMapping("/evaluation/{matricule}/{annee}")
    public ResponseEntity<List<Evaluation>> getEvaluations(@PathVariable String matricule,
                                                           @PathVariable String annee) {
        List<Evaluation> list = evaluationService.getEvaluationsByMatriculeAndAnnee(matricule, annee);
        return ResponseEntity.ok(list);
    }

    // Récupérer les résultats annuels d'un étudiant
    @GetMapping("/resultat/{matricule}")
    public ResponseEntity<List<ResultatAnnuel>> getResultats(@PathVariable String matricule) {
        return ResponseEntity.ok(resultatService.getByMatricule(matricule));
    }


}
