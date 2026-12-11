package tn.esprim.gestionfoyer.services;

import tn.esprim.gestionfoyer.dto.ReservationResponseDto;
import tn.esprim.gestionfoyer.entities.Reservation;

import java.util.Date;
import java.util.List;

public interface IReservationService {
    Reservation retrieveReservation(String reservationId);
    Reservation addReservation(Reservation r);
    void removeReservation(String reservationId);
    Reservation modifyReservation(Reservation reservation);
    Reservation ajouterReservation(Long idBloc , Long cinEtudiant);
    List<ReservationResponseDto> retrieveAllReservations();
    List<ReservationResponseDto> retrieveReservationsParEtudiant(Long cinEtudiant);
    Reservation annulerReservation(Long cinEtudiant);
    List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversite, String nomUniversite);
}
