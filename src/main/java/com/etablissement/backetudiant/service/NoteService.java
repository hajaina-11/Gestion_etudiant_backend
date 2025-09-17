package com.etablissement.backetudiant.service;

import com.etablissement.backetudiant.model.*;
import com.etablissement.backetudiant.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NoteService {
    private final NoteRepository noteRepository;
    private final EtudiantRepository etudiantRepository;
    private final MatiereRepository matiereRepository;

    public NoteService(NoteRepository noteRepository, EtudiantRepository etudiantRepository, MatiereRepository matiereRepository) {
        this.noteRepository = noteRepository;
        this.etudiantRepository = etudiantRepository;
        this.matiereRepository = matiereRepository;
    }

    public Note saveNote(Note note) {
        return noteRepository.save(note);
    }

    public boolean noteExists(String matricule, String codeMatiere, String niveau, String semestre) {
        return noteRepository.existsByEtudiantMatriculeAndMatiereCodeMatiereAndNiveauAndSemestre(matricule, codeMatiere, niveau, semestre);
    }

    public Optional<Etudiant> findEtudiant(String matricule) {
        return etudiantRepository.findById(matricule);
    }

    public Optional<Matiere> findMatiere(String code) {
        return matiereRepository.findById(code);
    }

    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    public Optional<Note> getNoteById(Long id) {
        return noteRepository.findById(id);
    }

    public void deleteNoteById(Long id) {
        noteRepository.deleteById(id);
    }
}
