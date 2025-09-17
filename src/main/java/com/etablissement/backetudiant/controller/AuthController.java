package com.etablissement.backetudiant.controller;

import com.etablissement.backetudiant.model.User;
import com.etablissement.backetudiant.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        User newUser = authService.register(user);
        return ResponseEntity.ok(newUser);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>>
    login(@RequestBody LoginRequest loginRequest) {
        boolean isAuthenticated = authService.login(loginRequest.getEmail(), loginRequest.getPassword());
        Map<String, Object> reponse = new HashMap<>();

        if (isAuthenticated) {
            reponse.put("success", true);
            reponse.put("message", "Connexion réussie !");
            return ResponseEntity.ok(reponse);
        } else {
            reponse.put("success", false);
            reponse.put("error", "Email ou mots de passe incorrect");
            return ResponseEntity.status(401).body(reponse);
        }
    }
}

// DTO pour la requête de connexion
class LoginRequest {
    private String email;
    private String password;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}