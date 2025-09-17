package com.etablissement.backetudiant.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "filiere")
public class Filiere {
    @Id
    @Column(name = "code_filiere")
    private String codeFiliere;

    @Column(name = "nom_filiere", nullable = false)
    private String nomFiliere;

    @Column(name = "responsable")
    private String responsable;

    @OneToMany(mappedBy = "filiere")
    private List<Etudiant> etudiants;

    @ManyToMany
    @JoinTable(
            name = "filiere_matiere",
            joinColumns = @JoinColumn(name = "code_filiere"),
            inverseJoinColumns = @JoinColumn(name = "code_matiere")
    )
    private List<Matiere> matieres;

    // Constructeurs, getters, setters
    public Filiere() {}
    public Filiere(String codeFiliere, String nomFiliere, String responsable) {
        this.codeFiliere = codeFiliere;
        this.nomFiliere = nomFiliere;
        this.responsable = responsable;
    }

    // Getters et setters


    public String getCodeFiliere() {
        return codeFiliere;
    }

    public void setCodeFiliere(String codeFiliere) {
        this.codeFiliere = codeFiliere;
    }

    public String getNomFiliere() {
        return nomFiliere;
    }

    public void setNomFiliere(String nomFiliere) {
        this.nomFiliere = nomFiliere;
    }

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }
}