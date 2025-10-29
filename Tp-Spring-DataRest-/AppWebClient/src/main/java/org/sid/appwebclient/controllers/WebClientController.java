package org.sid.appwebclient.controllers;

import org.sid.appwebclient.services.EtudiantWebClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class WebClientController {
    @Autowired
    private EtudiantWebClient etudiantWebClient;

    @GetMapping("/all")
    public Map getEtudiants() {
        return etudiantWebClient.getEtudiants();
    }

    @DeleteMapping("/supp/{p}")
    public String suppEtudiant(@PathVariable("p") long id) {
        return etudiantWebClient.deleteEtudiant(id);
    }
}
