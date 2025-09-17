package com.etablissement.backetudiant.repository;

import com.etablissement.backetudiant.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Map;

public interface EtudiantRepository extends JpaRepository<Etudiant, String> {

    // Nombre d'étudiants par niveau
    @Query("SELECT e.niveau AS niveau, COUNT(e) AS effectif FROM Etudiant e GROUP BY e.niveau")
    List<Map<String, Object>> countEtudiantsByNiveau();

    // Nombre d'étudiants par niveau et filière
    @Query("SELECT e.niveau AS niveau, e.filiere.codeFiliere AS filiere, COUNT(e) AS effectif FROM Etudiant e GROUP BY e.niveau, e.filiere.codeFiliere")
    List<Map<String, Object>> countEtudiantsByNiveauAndFiliere();
}