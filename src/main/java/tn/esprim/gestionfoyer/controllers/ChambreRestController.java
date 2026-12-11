package tn.esprim.gestionfoyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprim.gestionfoyer.entities.Chambre;
import tn.esprim.gestionfoyer.entities.TypeChambre;
import tn.esprim.gestionfoyer.services.ChambreServiceImpl;

import java.util.List;

@RestController
@Tag(name="Gestion Chambre")
@AllArgsConstructor
@RequestMapping("/chambre")
public class ChambreRestController {
    @Autowired
    private ChambreServiceImpl chambreServiceImpl;
    //http://localhost:8089/tpfoyer/chambre/retrieve-all-chambres
    @Operation(description = "recupere toutes les chambres de la base de donnees")
    @GetMapping("/retrieve-all-chambres")
    public List<Chambre> getChambres() {
        List<Chambre> listChambres = chambreServiceImpl.retrieveAllChambres();
        return listChambres;
    }
    // http://localhost:8089/tpfoyer/chambre/retrieve-chambre/8
    @Operation(description = "recupere une chambre par son id")
    @GetMapping("/retrieve-chambre/{chambre-id}")
    public Chambre retrieveChambre(@PathVariable("chambre-id") Long chId) {
        Chambre chambre = chambreServiceImpl.retrieveChambre(chId);
        return chambre;
    }
    // http://localhost:8089/tpfoyer/chambre/add-chambre
    @Operation(description = "ajoute une chambre a la base de donnees")
    @PostMapping("/add-chambre")
    public Chambre addChambre(@RequestBody Chambre c) {
        Chambre chambre = chambreServiceImpl.addChambre(c);
        return chambre;
    }
    // http://localhost:8089/tpfoyer/chambre/remove-chambre/{chambre-id}
    @Operation(description = "supprime une chambre de la base de donnees")
    @DeleteMapping("/remove-chambre/{chambre-id}")
    public void removeChambre(@PathVariable("chambre-id") Long chId) {
        chambreServiceImpl.removeChambre(chId);
    }
    // http://localhost:8089/tpfoyer/chambre/modify-chambre
    @Operation(description = "modifie une chambre de la base de donnees")
    @PutMapping("/modify-chambre")
    public Chambre modifyChambre(@RequestBody Chambre c) {
        Chambre chambre = chambreServiceImpl.modifyChambre(c);
        return chambre;
    }
    // http://localhost:8089/tpfoyer/chambre/get-chambre-par-nom-universite
    @Operation(description = "tala3 chambre f ay fac marbouta")
    @GetMapping("/getChambresParNomUniversite/{nomUniv}")
    public List<Chambre> getChambresParNomUniversite(@PathVariable ("nomUniv")String nomUniversite) {

        return chambreServiceImpl.getChambresParNomUniversite(nomUniversite);
    }
    @GetMapping("/non-reservees/{nomUniversite}/{type}")
    public List<Chambre> getNonReservees(@PathVariable("nomUniversite") String nomUniversite,
                                         @PathVariable("type") TypeChambre type) {
        return chambreServiceImpl.getChambresNonReserveParNomUniversiteEtTypeChambre(nomUniversite, type);
    }
}
