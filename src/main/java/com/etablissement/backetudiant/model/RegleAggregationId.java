package com.etablissement.backetudiant.model;

import java.io.Serializable;
import java.util.Objects;

public class RegleAggregationId implements Serializable {

    private String codeFiliere;
    private String codeMatiere;
    private String niveau;
    private String semestre;

    public RegleAggregationId() {}

    public RegleAggregationId(String codeFiliere, String codeMatiere, String niveau, String semestre) {
        this.codeFiliere = codeFiliere;
        this.codeMatiere = codeMatiere;
        this.niveau = niveau;
        this.semestre = semestre;
    }

    // Getters and Setters
    public String getCodeFiliere() {
        return codeFiliere;
    }

    public void setCodeFiliere(String codeFiliere) {
        this.codeFiliere = codeFiliere;
    }

    public String getCodeMatiere() {
        return codeMatiere;
    }

    public void setCodeMatiere(String codeMatiere) {
        this.codeMatiere = codeMatiere;
    }

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RegleAggregationId that = (RegleAggregationId) o;
        return Objects.equals(codeFiliere, that.codeFiliere) &&
                Objects.equals(codeMatiere, that.codeMatiere) &&
                Objects.equals(niveau, that.niveau) &&
                Objects.equals(semestre, that.semestre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codeFiliere, codeMatiere, niveau, semestre);
    }
}