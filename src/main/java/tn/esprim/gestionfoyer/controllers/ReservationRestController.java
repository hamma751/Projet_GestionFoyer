package tn.esprim.gestionfoyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprim.gestionfoyer.dto.ReservationResponseDto;
import tn.esprim.gestionfoyer.entities.Reservation;
import tn.esprim.gestionfoyer.services.ReservationServiceImpl;

import java.util.List;
@Tag(name = "Gestion des réservations")
@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationRestController {
    @Autowired
    private ReservationServiceImpl reservationServiceImpl;


    // http://localhost:8089/tpfoyer/reservation/retrieve-reservation/{reservation-id}
    @Operation(description = "recupere un reservation par son id")
    @GetMapping("/retrieve-reservation/{reservation-id}")
    public Reservation retrieveReservation(@PathVariable("reservation-id") String reservationId) {
        return reservationServiceImpl.retrieveReservation(reservationId);
    }

    // http://localhost:8089/tpfoyer/reservation/add-reservation
    @Operation(description = "ajoute un reservation")
    @PostMapping("/add-reservation")
    public Reservation addReservation(@RequestBody Reservation r) {
        return reservationServiceImpl.addReservation(r);
    }

    // http://localhost:8089/tpfoyer/reservation/remove-reservation/{reservation-id}
    @Operation(description = "supprime un reservation par son id")
    @DeleteMapping("/remove-reservation/{reservation-id}")
    public void removeReservation(@PathVariable("reservation-id") String reservationId) {
        reservationServiceImpl.removeReservation(reservationId);
    }

    // http://localhost:8089/tpfoyer/reservation/modify-reservation
    @Operation(description = "modifie un reservation")

    @PutMapping("/modify-reservation")
    public Reservation modifyReservation(@RequestBody Reservation r) {
        return reservationServiceImpl.modifyReservation(r);
    }
    // http://localhost:8089/tpfoyer/reservation/retrieve-all-reservations
    @Operation(description = "recupere tous les reservations")
    @GetMapping("/retrieve-all-reservations")
    public List<ReservationResponseDto> getReservations() {
        return reservationServiceImpl.retrieveAllReservations();
    }

    // http://localhost:8089/tpfoyer/reservation/reservations/etudiant/{cinEtudiant}
    @Operation(description = "recupere les reservations d'un etudiant")
    @GetMapping("/reservations/etudiant/{cinEtudiant}")
    public List<ReservationResponseDto> getReservationsParEtudiant(@PathVariable("cinEtudiant") Long cinEtudiant) {
        return reservationServiceImpl.retrieveReservationsParEtudiant(cinEtudiant);
    }
    @PostMapping("/ajouter-reservation/{idBloc}/{cin}")
    public Reservation ajouterReservation(@PathVariable("idBloc") Long idBloc, @PathVariable("cin") Long cin) {
        return reservationServiceImpl.ajouterReservation(idBloc, cin);
    }

    @PutMapping("/annuler-reservation/{cin}")
    public Reservation annulerReservation(@PathVariable("cin") Long cin) {
        return reservationServiceImpl.annulerReservation(cin);
    }

    // ex : /reservation/par-annee-universite?annee=2026-10-01&nomUniversite=ESPRIM
    @GetMapping("/par-annee-universite")
    public List<Reservation> getParAnneeEtUniversite(
            @RequestParam("annee") @org.springframework.format.annotation.DateTimeFormat(pattern = "yyyy-MM-dd") java.util.Date annee,
            @RequestParam("nomUniversite") String nomUniversite) {
        return reservationServiceImpl.getReservationParAnneeUniversitaireEtNomUniversite(annee, nomUniversite);
    }
}
