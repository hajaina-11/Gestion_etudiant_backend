package com.etablissement.backetudiant.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "etudiant")
public class Etudiant {
    @Id
    @Column(name = "matricule")
    private String matricule;

    @Column(name = "nom_etudiant", nullable = false)
    private String nomEtudiant;

    @Column(name = "prenom_etudiant", nullable = false)
    private String prenomEtudiant;

    @Column(name = "date_naiss", nullable = false)
    private LocalDate dateNaiss;

    @Enumerated(EnumType.STRING)
    @Column(name = "genre", nullable = false)
    private Genre genre;

    @Column(name = "cin", unique = true)
    private String cin;

    @Column(name = "niveau")
    private String niveau; // L1, L2, M1...

    @Column(name = "photo")
    private String photo; // URL ou nom de fichier



    @ManyToOne
    @JoinColumn(name = "code_filiere")
    private Filiere filiere;

    @OneToMany(mappedBy = "etudiant")
    private List<Note> notes;

    public enum Genre {
        M, F, Autre
    }

    public Etudiant() {
    }

    // Constructeurs, getters, setters


    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getNomEtudiant() {
        return nomEtudiant;
    }

    public void setNomEtudiant(String nomEtudiant) {
        this.nomEtudiant = nomEtudiant;
    }

    public String getPrenomEtudiant() {
        return prenomEtudiant;
    }

    public void setPrenomEtudiant(String prenomEtudiant) {
        this.prenomEtudiant = prenomEtudiant;
    }

    public LocalDate getDateNaiss() {
        return dateNaiss;
    }

    public void setDateNaiss(LocalDate dateNaiss) {
        this.dateNaiss = dateNaiss;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public Filiere getFiliere() {
        return filiere;
    }

    public void setFiliere(Filiere filiere) {
        this.filiere = filiere;
    }

    public String getCin() {
        return cin;
    }

    public void setCin(String cin) {
        this.cin = cin;
    }

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }
}