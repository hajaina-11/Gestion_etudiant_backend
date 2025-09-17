package com.etablissement.backetudiant.service;

import com.etablissement.backetudiant.model.FiliereMatiere;
import com.etablissement.backetudiant.model.Matiere;
import com.etablissement.backetudiant.repository.FiliereMatiereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FiliereMatiereService {

    @Autowired
    private FiliereMatiereRepository filiereMatiereRepository;

    public List<Matiere> getMatieresByFiliereAndNiveau(String codeFiliere, String niveau) {
        List<FiliereMatiere> fmList = filiereMatiereRepository.findByFiliereCodeFiliereAndNiveau(codeFiliere, niveau);
        return fmList.stream()
                .map(FiliereMatiere::getMatiere)
                .toList();
    }
}

