package com.etablissement.backetudiant.service;

import com.etablissement.backetudiant.model.Evaluation;
import com.etablissement.backetudiant.model.TypeEval;
import com.etablissement.backetudiant.repository.EvaluationRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EvaluationService {

    private final EvaluationRepository evaluationRepository;

    public EvaluationService(EvaluationRepository evaluationRepository) {
        this.evaluationRepository = evaluationRepository;
    }

    @Transactional
    public Evaluation updateNote(String matricule, String codeMatiere, String niveau, String semestre,
                                 String annee, TypeEval typeEval, Double nouvelleNote) {

        Optional<Evaluation> opt = evaluationRepository.findByMatriculeAndCodeMatiereAndNiveauAndSemestreAndAnneeAcademiqueAndTypeEval(
                matricule, codeMatiere, niveau, semestre, annee, typeEval
        );

        if (opt.isPresent()) {
            Evaluation eval = opt.get();
            eval.setNote(nouvelleNote);
            return evaluationRepository.save(eval);
        } else {
            throw new RuntimeException("Évaluation non trouvée pour cet étudiant et cette matière");
        }
    }

    // Supprimer la note
    @Transactional
    public void deleteEvaluation(String matricule, String codeMatiere, String niveau, String semestre,
                                 String annee, TypeEval typeEval) {

        Optional<Evaluation> opt = evaluationRepository.findByMatriculeAndCodeMatiereAndNiveauAndSemestreAndAnneeAcademiqueAndTypeEval(
                matricule, codeMatiere, niveau, semestre, annee, typeEval
        );

        opt.ifPresent(evaluationRepository::delete);
    }

    public Evaluation saveEvaluation(Evaluation evaluation) {
        Optional<Evaluation> existing = evaluationRepository
                .findByMatriculeAndCodeMatiereAndNiveauAndSemestreAndAnneeAcademiqueAndTypeEval(
                        evaluation.getMatricule(),
                        evaluation.getCodeMatiere(),
                        evaluation.getNiveau(),
                        evaluation.getSemestre(),
                        evaluation.getAnneeAcademique(),
                        evaluation.getTypeEval()
                );
        if (existing.isPresent()) {
            Evaluation e = existing.get();
            e.setNote(evaluation.getNote());
            return evaluationRepository.save(e);
        }
        return evaluationRepository.save(evaluation);
    }

    public List<Evaluation> getEvaluationsByMatriculeAndAnnee(String matricule, String annee) {
        if ("all".equalsIgnoreCase(matricule) && "all".equalsIgnoreCase(annee)) {
            return evaluationRepository.findAll();
        } else if ("all".equalsIgnoreCase(matricule)) {
            return evaluationRepository.findByAnneeAcademique(annee);
        } else if ("all".equalsIgnoreCase(annee)) {
            return evaluationRepository.findByMatricule(matricule);
        } else {
            return evaluationRepository.findByMatriculeAndAnneeAcademique(matricule, annee);
        }
    }


    public List<Evaluation> getEvaluationsByMatriculeSemestreNiveau(String matricule, String semestre, String niveau) {
        return evaluationRepository.findByMatriculeAndSemestreAndNiveau(matricule, semestre, niveau);
    }

}
