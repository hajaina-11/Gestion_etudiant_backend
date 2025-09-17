package com.etablissement.backetudiant.repository;

import com.etablissement.backetudiant.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteRepository extends JpaRepository<Note, Long> {
    boolean existsByEtudiantMatriculeAndMatiereCodeMatiereAndNiveauAndSemestre(
            String matricule, String codeMatiere, String niveau, String semestre);
            
}
