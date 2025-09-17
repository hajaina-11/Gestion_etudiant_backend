package com.etablissement.backetudiant.repository;

import com.etablissement.backetudiant.model.FiliereMatiere;
import com.etablissement.backetudiant.model.FiliereMatiereId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FiliereMatiereRepository extends JpaRepository<FiliereMatiere, FiliereMatiereId> {
    List<FiliereMatiere> findByFiliereCodeFiliere(String codeFiliere);
    List<FiliereMatiere> findByMatiereCodeMatiere(String codeMatiere);

    List<FiliereMatiere> findByFiliereCodeFiliereAndNiveau(String codeFiliere, String niveau);
}