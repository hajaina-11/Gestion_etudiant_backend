package com.etablissement.backetudiant.repository;

import com.etablissement.backetudiant.model.Evaluation;
import com.etablissement.backetudiant.model.TypeEval;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EvaluationRepository extends JpaRepository<Evaluation, Long> {

    Optional<Evaluation> findByMatriculeAndCodeMatiereAndNiveauAndSemestreAndAnneeAcademiqueAndTypeEval(
            String matricule, String codeMatiere, String niveau, String semestre, String anneeAcademique, TypeEval typeEval);

    List<Evaluation> findByMatriculeAndAnneeAcademique(String matricule, String anneeAcademique);

    List<Evaluation> findByMatriculeAndSemestreAndNiveau(String matricule, String semestre, String niveau);

    // Ajouter :
    List<Evaluation> findAll();

    List<Evaluation> findByMatricule(String matricule);
    List<Evaluation> findByAnneeAcademique(String annee);


}
