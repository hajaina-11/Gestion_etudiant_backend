package com.etablissement.backetudiant.service;

import com.etablissement.backetudiant.model.Filiere;
import com.etablissement.backetudiant.repository.FiliereRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FiliereService {
    private final FiliereRepository filiereRepository;

    public FiliereService(FiliereRepository filiereRepository) {
        this.filiereRepository = filiereRepository;
    }

    // Créer une nouvelle filière
    public Filiere saveFiliere(Filiere filiere) {
        return filiereRepository.save(filiere);
    }

    // Récupérer toutes les filières
    public List<Filiere> findAllFilieres() {
        return filiereRepository.findAll();
    }

    // Récupérer une filière par son code
    public Optional<Filiere> findFiliereById(String codeFiliere) {
        return filiereRepository.findById(codeFiliere);
    }

    // Mettre à jour une filière
    public Optional<Filiere> updateFiliere(String codeFiliere, Filiere updatedFiliere) {
        return filiereRepository.findById(codeFiliere).map(filiere -> {
            filiere.setNomFiliere(updatedFiliere.getNomFiliere());
            filiere.setResponsable(updatedFiliere.getResponsable());
            return filiereRepository.save(filiere);
        });
    }

    // Supprimer une filière
    public void deleteFiliere(String codeFiliere) {
        filiereRepository.deleteById(codeFiliere);
    }
}