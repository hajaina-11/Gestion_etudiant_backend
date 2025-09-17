package com.etablissement.backetudiant.service;

import com.etablissement.backetudiant.model.Filiere;
import com.etablissement.backetudiant.model.FiliereMatiere;
import com.etablissement.backetudiant.model.FiliereMatiereId;
import com.etablissement.backetudiant.model.Matiere;
import com.etablissement.backetudiant.repository.FiliereMatiereRepository;
import com.etablissement.backetudiant.repository.FiliereRepository;
import com.etablissement.backetudiant.repository.MatiereRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MatiereService {
    private final MatiereRepository matiereRepository;
    private final FiliereRepository filiereRepository;
    private final FiliereMatiereRepository filiereMatiereRepository;

    public MatiereService(MatiereRepository matiereRepository, FiliereRepository filiereRepository, FiliereMatiereRepository filiereMatiereRepository) {
        this.matiereRepository = matiereRepository;
        this.filiereRepository = filiereRepository;
        this.filiereMatiereRepository = filiereMatiereRepository;
    }

    public Matiere saveMatiere(Matiere matiere) {
        return matiereRepository.save(matiere);
    }

    public List<Matiere> findAllMatieres() {
        return matiereRepository.findAll();
    }

    public Optional<Matiere> findMatiereById(String codeMatiere) {
        return matiereRepository.findById(codeMatiere);
    }

    public Optional<Matiere> updateMatiere(String codeMatiere, Matiere updatedMatiere) {
        return matiereRepository.findById(codeMatiere).map(matiere -> {
            matiere.setLibelleMat(updatedMatiere.getLibelleMat());
            return matiereRepository.save(matiere);
        });
    }

    public void deleteMatiere(String codeMatiere) {
        matiereRepository.deleteById(codeMatiere);
    }

    public FiliereMatiere addFiliereMatiere(String codeFiliere, String codeMatiere, String niveau, String semestre, Integer poidMatiere) {
        Optional<Filiere> filiere = filiereRepository.findById(codeFiliere);
        Optional<Matiere> matiere = matiereRepository.findById(codeMatiere);

        if (filiere.isPresent() && matiere.isPresent()) {
            FiliereMatiere filiereMatiere = new FiliereMatiere(filiere.get(), matiere.get(), niveau, semestre, poidMatiere);
            return filiereMatiereRepository.save(filiereMatiere);
        }
        throw new IllegalArgumentException("Filière ou matière introuvable");
    }

    public List<FiliereMatiere> findFiliereMatieresByMatiere(String codeMatiere) {
        return filiereMatiereRepository.findByMatiereCodeMatiere(codeMatiere);
    }

    public void deleteFiliereMatiere(String codeFiliere, String codeMatiere, String niveau, String semestre) {
        FiliereMatiereId id = new FiliereMatiereId(codeFiliere, codeMatiere, niveau, semestre);
        filiereMatiereRepository.deleteById(id);
    }
}