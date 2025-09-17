package com.etablissement.backetudiant.service;

import com.etablissement.backetudiant.model.ResultatAnnuel;
import com.etablissement.backetudiant.model.Decision;
import com.etablissement.backetudiant.repository.ResultatAnnuelRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResultatAnnuelService {

    private final ResultatAnnuelRepository repository;

    public ResultatAnnuelService(ResultatAnnuelRepository repository) {
        this.repository = repository;
    }

    /**
     * Sauvegarde ou met à jour un résultat annuel pour un étudiant et une année donnée.
     * Si un résultat existe déjà pour le matricule et l'année, il est mis à jour ; sinon, un nouveau est créé.
     *
     * @param resultat Le résultat annuel à sauvegarder ou mettre à jour.
     * @return Le résultat annuel sauvegardé.
     * @throws IllegalArgumentException si les champs obligatoires sont nuls ou invalides.
     */
    @Transactional
    public ResultatAnnuel saveOrUpdate(ResultatAnnuel resultat) {
        if (resultat == null || resultat.getMatricule() == null || resultat.getAnneeAcademique() == null) {
            throw new IllegalArgumentException("Matricule et année académique sont requis.");
        }
        if (resultat.getMoyenneGenerale() != null && (resultat.getMoyenneGenerale() < 0 || resultat.getMoyenneGenerale() > 20)) {
            throw new IllegalArgumentException("Moyenne générale doit être entre 0 et 20.");
        }

        try {
            Optional<ResultatAnnuel> existing = repository.findByMatriculeAndAnneeAcademique(
                    resultat.getMatricule(), resultat.getAnneeAcademique()
            );
            if (existing.isPresent()) {
                ResultatAnnuel r = existing.get();
                r.setMoyenneGenerale(resultat.getMoyenneGenerale());
                r.setDecision(resultat.getDecision());
                return repository.save(r);
            }
            return repository.save(resultat);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la sauvegarde du résultat annuel : " + e.getMessage(), e);
        }
    }

    /**
     * Récupère tous les résultats annuels pour un étudiant donné par son matricule.
     *
     * @param matricule Le matricule de l'étudiant.
     * @return Liste des résultats annuels.
     * @throws IllegalArgumentException si le matricule est nul ou vide.
     */
    public List<ResultatAnnuel> getByMatricule(String matricule) {
        if (matricule == null || matricule.trim().isEmpty()) {
            throw new IllegalArgumentException("Matricule requis.");
        }
        try {
            return repository.findByMatricule(matricule);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la récupération des résultats par matricule : " + e.getMessage(), e);
        }
    }

    /**
     * Récupère tous les résultats annuels pour une année académique donnée.
     *
     * @param annee L'année académique (e.g., "2024-2025"). Si null, retourne tous les résultats.
     * @return Liste des résultats annuels.
     */
    public List<ResultatAnnuel> getByAnnee(String annee) {
        try {
            if (annee == null || annee.trim().isEmpty()) {
                return repository.findAll();
            }
            return repository.findByAnneeAcademique(annee);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la récupération des résultats par année : " + e.getMessage(), e);
        }
    }
}