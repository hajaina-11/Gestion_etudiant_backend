package com.etablissement.backetudiant.repository;

import com.etablissement.backetudiant.model.Matiere;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatiereRepository extends JpaRepository<Matiere, String> {
}