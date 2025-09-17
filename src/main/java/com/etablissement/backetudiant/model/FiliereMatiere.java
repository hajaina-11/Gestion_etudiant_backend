package com.etablissement.backetudiant.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "filiere_matiere")
public class FiliereMatiere {
    @EmbeddedId
    private FiliereMatiereId id;

    @ManyToOne
    @MapsId("codeFiliere")
    @JoinColumn(name = "code_filiere")
    private Filiere filiere;

    @ManyToOne
    @MapsId("codeMatiere")
    @JoinColumn(name = "code_matiere")
    @JsonBackReference
    private Matiere matiere;

    @Column(name = "niveau", nullable = false, insertable = false, updatable = false)
    private String niveau;

    @Column(name = "semestre", nullable = false, insertable = false, updatable = false)
    private String semestre;

    @Column(name = "poid_matiere", nullable = false)
    private Integer poidMatiere;

    // Constructeurs
    public FiliereMatiere() {}

    public FiliereMatiere(Filiere filiere, Matiere matiere, String niveau, String semestre, Integer poidMatiere) {
        this.filiere = filiere;
        this.matiere = matiere;
        this.niveau = niveau;
        this.semestre = semestre;
        this.poidMatiere = poidMatiere;
        this.id = new FiliereMatiereId(filiere.getCodeFiliere(), matiere.getCodeMatiere(), niveau, semestre);
    }

    // Getters et Setters
    public FiliereMatiereId getId() {
        return id;
    }

    public void setId(FiliereMatiereId id) {
        this.id = id;
    }

    public Filiere getFiliere() {
        return filiere;
    }

    public void setFiliere(Filiere filiere) {
        this.filiere = filiere;
    }

    public Matiere getMatiere() {
        return matiere;
    }

    public void setMatiere(Matiere matiere) {
        this.matiere = matiere;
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

    public Integer getPoidMatiere() {
        return poidMatiere;
    }

    public void setPoidMatiere(Integer poidMatiere) {
        this.poidMatiere = poidMatiere;
    }
}