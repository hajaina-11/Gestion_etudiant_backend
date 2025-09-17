package com.etablissement.backetudiant.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class FiliereMatiereId implements Serializable {
    @Column(name = "code_filiere")
    private String codeFiliere;

    @Column(name = "code_matiere")
    private String codeMatiere;

    @Column(name = "niveau")
    private String niveau;

    @Column(name = "semestre")
    private String semestre;

    // Constructeurs
    public FiliereMatiereId() {}

    public FiliereMatiereId(String codeFiliere, String codeMatiere, String niveau, String semestre) {
        this.codeFiliere = codeFiliere;
        this.codeMatiere = codeMatiere;
        this.niveau = niveau;
        this.semestre = semestre;
    }

    // Getters et Setters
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

    // Equals et HashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FiliereMatiereId that = (FiliereMatiereId) o;
        return codeFiliere.equals(that.codeFiliere) &&
                codeMatiere.equals(that.codeMatiere) &&
                niveau.equals(that.niveau) &&
                semestre.equals(that.semestre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codeFiliere, codeMatiere, niveau, semestre);
    }
}