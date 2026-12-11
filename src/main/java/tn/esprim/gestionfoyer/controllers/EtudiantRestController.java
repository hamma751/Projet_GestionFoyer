package tn.esprim.gestionfoyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprim.gestionfoyer.dto.EtudiantRequestDto;
import tn.esprim.gestionfoyer.dto.EtudiantResponseDto;
import tn.esprim.gestionfoyer.entities.Etudiant;
import tn.esprim.gestionfoyer.services.EtudiantServiceImpl;

import java.util.List;
@Tag(name = "Gestion des Etudiants")
@RestController
@AllArgsConstructor
@RequestMapping("/etudiant")
public class EtudiantRestController {
    @Autowired
    private EtudiantServiceImpl etudiantServiceImpl;

    // http://localhost:8089/tpfoyer/etudiant/retrieve-all-etudiants
    @Operation(description = "Récupérer tous les étudiants")
    @GetMapping("/retrieve-all-etudiants")
    public List<Etudiant> getEtudiants() {
        return etudiantServiceImpl.retrieveAllEtudiants();
    }

    // http://localhost:8089/tpfoyer/etudiant/retrieve-etudiant/{etudiant-id}
    @Operation(description = "Récupérer un étudiant par son ID")
    @GetMapping("/retrieve-etudiant/{etudiant-id}")
    public EtudiantResponseDto retrieveEtudiant(@PathVariable("etudiant-id") Long etudiantId) {
        return etudiantServiceImpl.retrieveEtudiant(etudiantId);
    }

    // http://localhost:8089/tpfoyer/etudiant/add-etudiant
    @Operation(description = "Ajouter un étudiant")
    @PostMapping("/add-etudiant")
    @ResponseStatus(HttpStatus.CREATED)
    public EtudiantResponseDto addEtudiant(@Valid @RequestBody EtudiantRequestDto
                                                   dto) {
        return etudiantServiceImpl.addEtudiant(dto);
    }

    // http://localhost:8089/tpfoyer/etudiant/remove-etudiant/{etudiant-id}
    @Operation(description = "Supprimer un étudiant par son ID")
    @DeleteMapping("/remove-etudiant/{etudiant-id}")
    public void removeEtudiant(@PathVariable("etudiant-id") Long etudiantId) {
        etudiantServiceImpl.removeEtudiant(etudiantId);
    }

    // http://localhost:8089/tpfoyer/etudiant/modify-etudiant
    @Operation(description = "Modifier un étudiant")
    @PutMapping("/modify-etudiant")
    public Etudiant modifyEtudiant(@RequestBody Etudiant e) {
        return etudiantServiceImpl.modifyEtudiant(e);
    }
}
