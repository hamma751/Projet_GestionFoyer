package tn.esprim.gestionfoyer.dto;

import tn.esprim.gestionfoyer.entities.TypeChambre;

import java.util.List;

public record ReservationResponseDto(String idReservation,
                                     String anneeUniversitaire,
                                     boolean estValide,
                                     Long numeroChambre,
                                     TypeChambre typeChambre,
                                     String nomBloc,
                                     List<String> etudiants) {
}
