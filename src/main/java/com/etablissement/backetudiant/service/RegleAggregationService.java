package com.etablissement.backetudiant.service;

import com.etablissement.backetudiant.model.RegleAggregation;
import com.etablissement.backetudiant.model.RegleAggregationId;
import com.etablissement.backetudiant.repository.RegleAggregationRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RegleAggregationService {

    private final RegleAggregationRepository regleRepository;

    public RegleAggregationService(RegleAggregationRepository regleRepository) {
        this.regleRepository = regleRepository;
    }

    @Transactional
    public RegleAggregation saveOrUpdate(RegleAggregation regle) {
        RegleAggregationId id = new RegleAggregationId(regle.getCodeFiliere(), regle.getCodeMatiere(), regle.getNiveau(), regle.getSemestre());
        Optional<RegleAggregation> existing = regleRepository.findById(id);
        if (existing.isPresent()) {
            RegleAggregation e = existing.get();
            e.setWCc(regle.getWCc());
            e.setWExam(regle.getWExam());
            e.setWPratique(regle.getWPratique());
            e.setWTp(regle.getWTp());
            return regleRepository.save(e);
        }
        return regleRepository.save(regle);
    }

    public List<RegleAggregation> getAllRegles() {
        return regleRepository.findAll();
    }

    @Transactional
    public void deleteRegle(RegleAggregation regle) {
        RegleAggregationId id = new RegleAggregationId(regle.getCodeFiliere(), regle.getCodeMatiere(), regle.getNiveau(), regle.getSemestre());
        regleRepository.deleteById(id);
    }
}