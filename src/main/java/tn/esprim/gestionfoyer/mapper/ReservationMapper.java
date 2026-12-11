package tn.esprim.gestionfoyer.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import tn.esprim.gestionfoyer.dto.ReservationResponseDto;
import tn.esprim.gestionfoyer.entities.Etudiant;
import tn.esprim.gestionfoyer.entities.Reservation;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    @Mapping(source = "anneeUniversitaire", target = "anneeUniversitaire", qualifiedByName = "annee")
    @Mapping(source = "chambre.numeroChambre", target = "numeroChambre")
    @Mapping(source = "chambre.typeC", target = "typeChambre")
    @Mapping(source = "chambre.bloc.nomBloc", target = "nomBloc")
    ReservationResponseDto toResponseDto(Reservation reservation);

    List<ReservationResponseDto> toResponseDtos(List<Reservation> reservations);

    // Etudiant -> "Nom Prénom"
    default String nomComplet(Etudiant etudiant) {
        return etudiant.getNom() + " " + etudiant.getPrenom();
    }

    // Date -> "2026-2027"
    @Named("annee")
    default String annee(Date date) {
        if (date == null) return null;
        Calendar c = new GregorianCalendar();
        c.setTime(date);
        int debut = c.get(Calendar.MONTH) >= Calendar.SEPTEMBER ? c.get(Calendar.YEAR) : c.get(Calendar.YEAR) - 1;
        return debut + "-" + (debut + 1);
    }
}
