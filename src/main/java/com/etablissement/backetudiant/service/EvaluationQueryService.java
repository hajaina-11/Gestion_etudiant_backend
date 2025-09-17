package com.etablissement.backetudiant.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class EvaluationQueryService {

    private final JdbcTemplate jdbc;

    public EvaluationQueryService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    /**
     * Liste les évaluations d'une filière pour une année donnée.
     * niveau & semestre sont optionnels (passer null si non utilisés).
     */
    public List<Map<String, Object>> getEvaluationsByFiliereAndAnnee(
            String codeFiliere,
            String anneeAcademique,
            String niveau,
            String semestre) {

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ev.id, ev.matricule, etu.nom_etudiant AS nom, etu.prenom_etudiant AS prenom, ")
                .append("ev.code_matiere AS code_matiere, m.libelle_mat AS libelle_mat, ")
                .append("ev.note, ev.niveau, ev.semestre, ev.type_eval, ev.annee_academique, fm.poid_matiere ")
                .append("FROM evaluation ev ")
                .append("JOIN etudiant etu ON etu.matricule = ev.matricule ")
                .append("JOIN filiere_matiere fm ON fm.code_matiere = ev.code_matiere AND fm.code_filiere = ? ")
                .append("LEFT JOIN matiere m ON m.code_matiere = ev.code_matiere ")
                .append("WHERE ev.annee_academique = ? ");

        List<Object> params = new ArrayList<>();
        params.add(codeFiliere);         // param 1 used in JOIN filiere_matiere
        params.add(anneeAcademique);     // param 2 used in WHERE ev.annee_academique

        if (niveau != null && !niveau.isBlank()) {
            sql.append(" AND ev.niveau = ? ");
            params.add(niveau);
        }
        if (semestre != null && !semestre.isBlank()) {
            sql.append(" AND ev.semestre = ? ");
            params.add(semestre);
        }

        sql.append(" ORDER BY etu.nom_etudiant, etu.prenom_etudiant, ev.code_matiere");

        return jdbc.queryForList(sql.toString(), params.toArray());
    }
}
