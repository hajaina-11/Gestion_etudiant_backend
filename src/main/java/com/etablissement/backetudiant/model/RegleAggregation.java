package com.etablissement.backetudiant.model;

import jakarta.persistence.*;

@Entity
@Table(name = "regle_aggregation")
@IdClass(RegleAggregationId.class)
public class RegleAggregation {

    @Id
    @Column(name = "code_filiere")
    private String codeFiliere;

    @Id
    @Column(name = "code_matiere")
    private String codeMatiere;

    @Id
    private String niveau;

    @Id
    private String semestre;

    @Column(name = "w_cc")
    private Double wCc = 0.0;

    @Column(name = "w_exam")
    private Double wExam = 1.0;

    @Column(name = "w_pratique")
    private Double wPratique = 0.0;

    @Column(name = "w_tp")
    private Double wTp = 0.0;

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

    public Double getWCc() {
        return wCc;
    }

    public void setWCc(Double wCc) {
        this.wCc = wCc;
    }

    public Double getWExam() {
        return wExam;
    }

    public void setWExam(Double wExam) {
        this.wExam = wExam;
    }

    public Double getWPratique() {
        return wPratique;
    }

    public void setWPratique(Double wPratique) {
        this.wPratique = wPratique;
    }

    public Double getWTp() {
        return wTp;
    }

    public void setWTp(Double wTp) {
        this.wTp = wTp;
    }
}