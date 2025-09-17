package com.etablissement.backetudiant.controller;

import com.etablissement.backetudiant.model.Etudiant;
import com.etablissement.backetudiant.service.EtudiantService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {
    private final EtudiantService etudiantService;

    public EtudiantController(EtudiantService etudiantService) {
        this.etudiantService = etudiantService;
    }

    // Créer un nouvel étudiant
    @PostMapping
    public Etudiant createEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.saveEtudiant(etudiant);
    }

    // Récupérer tous les étudiants
    @GetMapping
    public List<Etudiant> getAllEtudiants() {
        return etudiantService.findAllEtudiants();
    }

    // Récupérer un étudiant par son matricule
    @GetMapping("/{matricule}")
    public ResponseEntity<Etudiant> getEtudiantById(@PathVariable String matricule) {
        return etudiantService.findEtudiantById(matricule)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Mettre à jour un étudiant
    @PutMapping("/{matricule}")
    public ResponseEntity<Etudiant> updateEtudiant(@PathVariable String matricule, @RequestBody Etudiant etudiant) {
        return etudiantService.updateEtudiant(matricule, etudiant)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping(value = "/upload/{matricule}", consumes = "multipart/form-data")
    public ResponseEntity<?> updateEtudiantWithPhoto(
            @PathVariable String matricule,
            @RequestPart("etudiant") String etudiantJson,
            @RequestPart(value = "photo", required = false) MultipartFile photoFile
    ) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());
            mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

            Etudiant etudiant = mapper.readValue(etudiantJson, Etudiant.class);

            if (photoFile != null && !photoFile.isEmpty()) {
                String fileName = UUID.randomUUID() + "_" + photoFile.getOriginalFilename();
                String uploadDir = System.getProperty("user.dir") + "/uploads/";
                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();
                File destination = new File(uploadDir + fileName);
                photoFile.transferTo(destination);
                etudiant.setPhoto(fileName);
            }

            return etudiantService.updateEtudiant(matricule, etudiant)
                    .map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.notFound().build());

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur JSON : " + e.getMessage());
        }
    }


    // Supprimer un étudiant
    @DeleteMapping("/{matricule}")
    public ResponseEntity<Void> deleteEtudiant(@PathVariable String matricule) {
        etudiantService.deleteEtudiant(matricule);
        return ResponseEntity.noContent().build();
    }


    @PostMapping(value = "/upload", consumes = "multipart/form-data")
    public ResponseEntity<?> createEtudiantWithPhoto(
            @RequestPart("etudiant") String etudiantJson,
            @RequestPart("photo") MultipartFile photoFile
    ) {
        try {
            // 🧠 Configuration ObjectMapper pour LocalDate
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());
            mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

            Etudiant etudiant = mapper.readValue(etudiantJson, Etudiant.class);

            // 📁 Création d’un chemin absolu et sûr vers un dossier local
            String fileName = UUID.randomUUID() + "_" + photoFile.getOriginalFilename();

            // Utilise le dossier "uploads" dans le répertoire du projet
            String uploadDir = System.getProperty("user.dir") + "/uploads/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs(); // Crée le dossier s’il n’existe pas

            File destination = new File(uploadDir + fileName);
            photoFile.transferTo(destination);

            // Stocke uniquement le nom du fichier (ou chemin relatif si besoin)
            etudiant.setPhoto(fileName);

            Etudiant saved = etudiantService.saveEtudiant(etudiant);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur JSON : " + e.getMessage());
        }
    }

    @GetMapping("/photo/{filename}")
    public ResponseEntity<Resource> getPhoto(@PathVariable String filename) {
        try {
            String uploadDir = System.getProperty("user.dir") + "/uploads/";
            Path filePath = Paths.get(uploadDir).resolve(filename).normalize();
            Resource resource = new UrlResource(filePath.toUri());

            if (!resource.exists() || !resource.isReadable()) {
                return ResponseEntity.notFound().build();
            }

            // Deviner le type MIME (image/jpeg, image/png...)
            String contentType = Files.probeContentType(filePath);
            if (contentType == null) {
                contentType = "application/octet-stream"; // fallback
            }

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + filename + "\"")
                    .body(resource);

        } catch (MalformedURLException e) {
            return ResponseEntity.status(500).body(null);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
}