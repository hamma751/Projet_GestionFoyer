package tn.esprim.gestionfoyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprim.gestionfoyer.entities.Foyer;
import tn.esprim.gestionfoyer.services.FoyerServiceImpl;

import java.util.List;
@Tag(name = "Gestion des foyers")
@RestController
@AllArgsConstructor
@RequestMapping("/foyer")
public class FoyerRestController {
    @Autowired
    private FoyerServiceImpl foyerServiceImpl;

    // http://localhost:8089/tpfoyer/foyer/retrieve-all-foyers
    @Operation(description = "Récupérer tous les foyers")
    @GetMapping("/retrieve-all-foyers")
    public List<Foyer> getFoyers() {
        return foyerServiceImpl.retrieveAllFoyers();
    }

    // http://localhost:8089/tpfoyer/foyer/retrieve-foyer/{foyer-id}
    @Operation(description = "Récupérer un foyer par son id")
    @GetMapping("/retrieve-foyer/{foyer-id}")
    public Foyer retrieveFoyer(@PathVariable("foyer-id") Long foyerId) {
        return foyerServiceImpl.retrieveFoyer(foyerId);
    }

    // http://localhost:8089/tpfoyer/foyer/add-foyer
    @Operation(description = "Ajouter un foyer")
    @PostMapping("/add-foyer")
    public Foyer addFoyer(@RequestBody Foyer f) {
        return foyerServiceImpl.addFoyer(f);
    }

    // http://localhost:8089/tpfoyer/foyer/remove-foyer/{foyer-id}
    @Operation(description = "Supprimer un foyer par son id")
    @DeleteMapping("/remove-foyer/{foyer-id}")
    public void removeFoyer(@PathVariable("foyer-id") Long foyerId) {
        foyerServiceImpl.removeFoyer(foyerId);
    }

    // http://localhost:8089/tpfoyer/foyer/modify-foyer
    @Operation(description ="Modifier un foyer")

    @PutMapping("/modify-foyer")
    public Foyer modifyFoyer(@RequestBody Foyer f) {
        return foyerServiceImpl.modifyFoyer(f);
    }

    @PostMapping("/add-foyer-to-universite/{idUniversite}")
    public Foyer ajouterFoyerEtAffecterAUniversite(@RequestBody Foyer foyer ,
                                                   @PathVariable("idUniversite") Long idUniversite ){
        return foyerServiceImpl.ajouterFoyerEtAffecterAUniversite(foyer ,idUniversite);}

}
