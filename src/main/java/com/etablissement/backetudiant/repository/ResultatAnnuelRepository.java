package com.etablissement.backetudiant.repository;

import com.etablissement.backetudiant.model.ResultatAnnuel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ResultatAnnuelRepository extends JpaRepository<ResultatAnnuel, Long> {

    List<ResultatAnnuel> findByMatricule(String matricule);

    @Query("SELECT r FROM ResultatAnnuel r WHERE r.matricule = :matricule AND r.anneeAcademique = :anneeAcademique")
    Optional<ResultatAnnuel> findByMatriculeAndAnneeAcademique(String matricule, String anneeAcademique);

    @Query("SELECT r FROM ResultatAnnuel r WHERE r.anneeAcademique = :annee")
    List<ResultatAnnuel> findByAnneeAcademique(String annee);
}