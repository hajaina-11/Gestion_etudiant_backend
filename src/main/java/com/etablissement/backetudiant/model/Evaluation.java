package com.etablissement.backetudiant.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;

@Entity
@Table(name = "evaluation",
        uniqueConstraints = @UniqueConstraint(columnNames = {"matricule","code_matiere","niveau","semestre","annee_academique","type_eval"}))
public class Evaluation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String matricule;

    @Column(name = "code_matiere")
    private String codeMatiere;
    private String niveau;
    private String semestre;
    private String anneeAcademique;

    @Enumerated(EnumType.STRING)
    private TypeEval typeEval;

    private Double note;

    @CreationTimestamp
    private Timestamp createdAt;


    // getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }

    public String getCodeMatiere() { return codeMatiere; }
    public void setCodeMatiere(String codeMatiere) { this.codeMatiere = codeMatiere; }

    public String getNiveau() { return niveau; }
    public void setNiveau(String niveau) { this.niveau = niveau; }

    public String getSemestre() { return semestre; }
    public void setSemestre(String semestre) { this.semestre = semestre; }

    public String getAnneeAcademique() { return anneeAcademique; }
    public void setAnneeAcademique(String anneeAcademique) { this.anneeAcademique = anneeAcademique; }

    public TypeEval getTypeEval() { return typeEval; }
    public void setTypeEval(TypeEval typeEval) { this.typeEval = typeEval; }

    public Double getNote() { return note; }
    public void setNote(Double note) { this.note = note; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
