package com.etablissement.backetudiant.service;

import com.etablissement.backetudiant.model.Etudiant;
import com.etablissement.backetudiant.repository.EtudiantRepository;
import com.etablissement.backetudiant.repository.FiliereRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class EtudiantService {
    private final EtudiantRepository etudiantRepository;
    private final FiliereRepository filiereRepository;

    public EtudiantService(EtudiantRepository etudiantRepository, FiliereRepository filiereRepository) {
        this.etudiantRepository = etudiantRepository;
        this.filiereRepository = filiereRepository;
    }

    // Créer un nouvel étudiant
    public Etudiant saveEtudiant(Etudiant etudiant) {
        // Validation : Vérifier que la date de naissance n'est pas dans le futur
        if (etudiant.getDateNaiss().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La date de naissance ne peut pas être dans le futur.");
        }
        // Validation : Vérifier que la filière existe si spécifiée
        if (etudiant.getFiliere() != null && etudiant.getFiliere().getCodeFiliere() != null) {
            filiereRepository.findById(etudiant.getFiliere().getCodeFiliere())
                    .orElseThrow(() -> new IllegalArgumentException("La filière spécifiée n'existe pas."));
        }

        if (etudiant.getCin() == null || etudiant.getCin().length() < 5) {
            throw new IllegalArgumentException("Le CIN est invalide");
        }
        if (etudiant.getNiveau() == null || etudiant.getNiveau().isEmpty()) {
            throw new IllegalArgumentException("Le niveau est requis");
        }


        return etudiantRepository.save(etudiant);
    }

    // Récupérer tous les étudiants
    public List<Etudiant> findAllEtudiants() {
        return etudiantRepository.findAll();
    }

    // Récupérer un étudiant par son matricule
    public Optional<Etudiant> findEtudiantById(String matricule) {
        return etudiantRepository.findById(matricule);
    }

    // Mettre à jour un étudiant
    public Optional<Etudiant> updateEtudiant(String matricule, Etudiant updatedEtudiant) {
        // Validation : Vérifier que la date de naissance n'est pas dans le futur
        if (updatedEtudiant.getDateNaiss().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La date de naissance ne peut pas être dans le futur.");
        }
        // Validation : Vérifier que la filière existe si spécifiée
        if (updatedEtudiant.getFiliere() != null && updatedEtudiant.getFiliere().getCodeFiliere() != null) {
            filiereRepository.findById(updatedEtudiant.getFiliere().getCodeFiliere())
                    .orElseThrow(() -> new IllegalArgumentException("La filière spécifiée n'existe pas."));
        }
        return etudiantRepository.findById(matricule).map(etudiant -> {
            etudiant.setNomEtudiant(updatedEtudiant.getNomEtudiant());
            etudiant.setPrenomEtudiant(updatedEtudiant.getPrenomEtudiant());
            etudiant.setCin(updatedEtudiant.getCin());
            etudiant.setPhoto(updatedEtudiant.getPhoto());
            etudiant.setNiveau(updatedEtudiant.getNiveau());
            etudiant.setDateNaiss(updatedEtudiant.getDateNaiss());
            etudiant.setGenre(updatedEtudiant.getGenre());
            etudiant.setFiliere(updatedEtudiant.getFiliere());
            return etudiantRepository.save(etudiant);
        });
    }

    // Supprimer un étudiant
    public void deleteEtudiant(String matricule) {
        etudiantRepository.deleteById(matricule);
    }

    public List<Map<String, Object>> getEffectifParNiveau() {
        return etudiantRepository.countEtudiantsByNiveau();
    }

    public List<Map<String, Object>> getEffectifParNiveauEtFiliere() {
        return etudiantRepository.countEtudiantsByNiveauAndFiliere();
    }
}