package tn.esprim.gestionfoyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprim.gestionfoyer.entities.Universite;
import tn.esprim.gestionfoyer.services.UniversiteServiceImpl;

import java.util.List;
@Tag(name = "Gestion des Universite")
@RestController
@AllArgsConstructor
@RequestMapping("/universite")
public class UniversiteRestController {
    @Autowired
    private UniversiteServiceImpl universiteServiceImpl;

    // http://localhost:8089/tpfoyer/universite/retrieve-all-universites
    @Operation(description = "recuperer toutes les universites")
    @GetMapping("/retrieve-all-universites")
    public List<Universite> getUniversites() {
        return universiteServiceImpl.retrieveAllUniversites();
    }

    // http://localhost:8089/tpfoyer/universite/retrieve-universite/{universite-id}
    @Operation(description = "recuperer une universite par son id")
    @GetMapping("/retrieve-universite/{universite-id}")
    public Universite retrieveUniversite(@PathVariable("universite-id") Long universiteId) {
        return universiteServiceImpl.retrieveUniversite(universiteId);
    }

    // http://localhost:8089/tpfoyer/universite/add-universite
    @Operation(description = "ajouter une universite")
    @PostMapping("/add-universite")
    public Universite addUniversite(@RequestBody Universite u) {
        return universiteServiceImpl.addUniversite(u);
    }

    // http://localhost:8089/tpfoyer/universite/remove-universite/{universite-id}
    @Operation(description = "supprimer une universite par son id")
    @DeleteMapping("/remove-universite/{universite-id}")
    public void removeUniversite(@PathVariable("universite-id") Long universiteId) {
        universiteServiceImpl.removeUniversite(universiteId);
    }

    // http://localhost:8089/tpfoyer/universite/modify-universite
    @Operation(description = "modifier une universite")
    @PutMapping("/modify-universite")
    public Universite modifyUniversite(@RequestBody Universite u) {
        return universiteServiceImpl.modifyUniversite(u);
    }
    // http://localhost:8089/tpfoyer/universite/retrieve-universite/{nomUniversite}
    @Operation(description = "recuperer une universite par son nom")
    @GetMapping("/retrieve-universite/{nomUniversite}")
    public Universite retrieveNomUniversite(@PathVariable("nomUniversite") String nomUniversite) {
        return universiteServiceImpl.retrieveNomUniversite(nomUniversite);
    }
    // http://localhost:8089/tpfoyer/universite/affecterFoyerAUniversitaire/{foyerId}/{nomUniversite}
    @Operation(description = "affecter un foyer a une universite")
    @PostMapping("/affecterFoyerAUniversitaire/{foyerId}/{nomUniversite}")
    public Universite affecterFoyerAUniversitaire(@PathVariable("foyerId") Long foyerId, @PathVariable("nomUniversite") String nomUniversite) {
        return universiteServiceImpl.affecterFoyerAUniversitaire(foyerId, nomUniversite);}
    // http://localhost:8089/tpfoyer/universite/deaffecterFoyerAUniversitaire/{idUniversite}
    @Operation(description = "deaffecter un foyer a une universite")
    @PutMapping("/deaffecterFoyerAUniversite/{idUniversite}")
    public Universite deaffecterFoyerAUniversite(@PathVariable("idUniversite") Long idUniversite) {
        return universiteServiceImpl.deaffecterFoyerAUniversite(idUniversite);}
}
