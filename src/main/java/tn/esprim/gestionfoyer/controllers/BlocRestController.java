package tn.esprim.gestionfoyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprim.gestionfoyer.entities.Bloc;
import tn.esprim.gestionfoyer.services.BlocServiceImpl;

import java.util.List;
@Tag(name = "Gestion blocs")
@RestController
@AllArgsConstructor
@RequestMapping("/bloc")
public class BlocRestController {
    @Autowired
    private BlocServiceImpl blocServiceImpl;

    // http://localhost:8089/tpfoyer/bloc/retrieve-all-blocs
    @Operation(description = "Récupérer tous les blocs")
    @GetMapping("/retrieve-all-blocs")
    public List<Bloc> getBlocs() {
        return blocServiceImpl.retrieveAllBlocs();
    }
    @Operation(description = "Récupérer un bloc par son id")
    // http://localhost:8089/tpfoyer/bloc/retrieve-bloc/{bloc-id}
    @GetMapping("/retrieve-bloc/{bloc-id}")
    public Bloc retrieveBloc(@PathVariable("bloc-id") Long blocId) {
        return blocServiceImpl.retrieveBloc(blocId);
    }

    // http://localhost:8089/tpfoyer/bloc/add-bloc
    @Operation(description = "Ajouter un bloc")
    @PostMapping("/add-bloc")
    public Bloc addBloc(@RequestBody Bloc b) {
        return blocServiceImpl.addBloc(b);
    }

    // http://localhost:8089/tpfoyer/bloc/remove-bloc/{bloc-id}
    @Operation(description = "Supprimer un bloc")
    @DeleteMapping("/remove-bloc/{bloc-id}")
    public void removeBloc(@PathVariable("bloc-id") Long blocId) {
        blocServiceImpl.removeBloc(blocId);
    }

    // http://localhost:8089/tpfoyer/bloc/modify-bloc
    @Operation(description = "Modifier un bloc")
    @PutMapping("/modify-bloc")
    public Bloc modifyBloc(@RequestBody Bloc b) {
        return blocServiceImpl.modifyBloc(b);
    }
    // http://localhost:8089/tpfoyer/bloc/add-rooms-to-bloc
    @PutMapping("/affect-chambres-a-bloc/{blocId}")
    public Bloc affecterChambresABloc(@PathVariable("blocId")Long idBloc ,
                                      @RequestBody List<Long> numChambre) {
        return blocServiceImpl.affecterChambresABloc(numChambre , idBloc);
    }
}
