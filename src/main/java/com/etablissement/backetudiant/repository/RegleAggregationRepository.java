package com.etablissement.backetudiant.repository;

import com.etablissement.backetudiant.model.RegleAggregation;
import com.etablissement.backetudiant.model.RegleAggregationId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegleAggregationRepository extends JpaRepository<RegleAggregation, RegleAggregationId> {
}