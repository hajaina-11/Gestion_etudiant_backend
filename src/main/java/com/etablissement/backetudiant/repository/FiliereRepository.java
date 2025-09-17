package com.etablissement.backetudiant.repository;

import com.etablissement.backetudiant.model.Filiere;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FiliereRepository extends JpaRepository<Filiere, String> {
}