package com.etablissement.backetudiant.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "matiere")
public class Matiere {
    @Id
    @Column(name = "code_matiere")
    private String codeMatiere;

    @Column(name = "libelle_mat", nullable = false)
    private String libelleMat;

    @OneToMany(mappedBy = "matiere", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<FiliereMatiere> filiereMatieres;

    // Constructeurs
    public Matiere() {}

    public Matiere(String codeMatiere, String libelleMat) {
        this.codeMatiere = codeMatiere;
        this.libelleMat = libelleMat;
    }

    // Getters et Setters
    public String getCodeMatiere() {
        return codeMatiere;
    }

    public void setCodeMatiere(String codeMatiere) {
        this.codeMatiere = codeMatiere;
    }

    public String getLibelleMat() {
        return libelleMat;
    }

    public void setLibelleMat(String libelleMat) {
        this.libelleMat = libelleMat;
    }

    public List<FiliereMatiere> getFiliereMatieres() {
        return filiereMatieres;
    }

    public void setFiliereMatieres(List<FiliereMatiere> filiereMatieres) {
        this.filiereMatieres = filiereMatieres;
    }
}