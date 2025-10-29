package org.sid.app.controllers;

import org.sid.app.clients.EtudiantClient;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
public class EtudiantController {
    private final EtudiantClient etudiantClient;

    public EtudiantController(EtudiantClient etudiantClient) {
        this.etudiantClient = etudiantClient;
    }

    @GetMapping("/api/etudiants")
    public List<Map<String, Object>> getAllEtudiants() {
        Map<String, Object> response = etudiantClient.getAllEtudiants();
        Map<String, Object> embedded = (Map<String, Object>) response.get("_embedded");
        return (List<Map<String, Object>>) embedded.get("etudiants");
    }
}