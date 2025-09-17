package com.etablissement.backetudiant.model;

import jakarta.persistence.*;

@Entity
@Table(
        name = "note",
        uniqueConstraints = @UniqueConstraint(columnNames = {"matricule", "code_matiere", "niveau", "semestre"})
)
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "matricule", nullable = false)
    private Etudiant etudiant;

    @ManyToOne
    @JoinColumn(name = "code_matiere", nullable = false)
    private Matiere matiere;

    @Column(name = "niveau", nullable = false)
    private String niveau;

    @Column(name = "semestre", nullable = false)
    private String semestre;

    @Column(name = "note", nullable = false)
    private Double note;

    public Note() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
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

    public Double getNote() {
        return note;
    }

    public void setNote(Double note) {
        this.note = note;
    }
}
