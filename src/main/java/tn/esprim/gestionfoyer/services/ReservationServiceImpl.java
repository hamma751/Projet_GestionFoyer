package tn.esprim.gestionfoyer.services;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprim.gestionfoyer.entities.*;
import tn.esprim.gestionfoyer.repositories.BlocRepository;
import tn.esprim.gestionfoyer.repositories.EtudiantRepository;
import tn.esprim.gestionfoyer.repositories.ReservationRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class ReservationServiceImpl implements IReservationService {
    @Autowired
    private ReservationRepository reservationRepository;
    private BlocRepository blocRepository;
    private EtudiantRepository etudiantRepository;

    public List<Reservation> retrieveAllReservations() {
        return reservationRepository.findAll();
    }
    public Reservation retrieveReservation(String reservationId) {
        return reservationRepository.findById(reservationId).get();
    }
    public Reservation addReservation(Reservation r) {
        return reservationRepository.save(r);
    }
    public void removeReservation(String reservationId) {
        reservationRepository.deleteById(reservationId);
    }
    public Reservation modifyReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }
    @Override
    @Transactional
    public Reservation ajouterReservation(Long idBloc ,Long cinEtudiant){
        Bloc bloc =blocRepository.findById(idBloc).orElseThrow(() -> new IllegalArgumentException("Bloc introuvable"));
        Etudiant etudiant = etudiantRepository.findByCin(cinEtudiant);
        if (etudiant == null){
            throw new IllegalArgumentException("Etudiant intouvable : "+cinEtudiant);
        }
        final String anneeUniversitaire = calculerAnneeUniversitaire(LocalDate.now());
        for (Chambre c : bloc.getChambres()){
            for (Reservation r : c.getReservations()){
                if (r.getEtudiants().contains(etudiant) && estDeAnnee(r, anneeUniversitaire)){
                    throw new RuntimeException("l'etudiant a deja une reservation dans ce bloc a cette annee universitaire");
                }
            }
        }

        Chambre chambreDisponible = bloc.getChambres().stream()
                .filter(c -> nbReservation(c, anneeUniversitaire) < capacite(c.getTypeC()))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Aucune chambre disponible dans ce bloc"));

        Reservation reservation = new Reservation();
        reservation.setAnneeUniversitaire(new java.util.Date());
        reservation.setEstValide(true);
        reservation.setChambre(chambreDisponible);
        reservation.setEtudiants(List.of(etudiant));
        return reservationRepository.save(reservation);
    }

    private String calculerAnneeUniversitaire(LocalDate date){
        int debut=date.getMonthValue() >= 9 ? date.getYear() : date.getYear() - 1;
        return debut + "-" +(debut+1);
    }

    private boolean estDeAnnee(Reservation r, String anneeUniversitaire){
        if (r.getAnneeUniversitaire() == null) return false;
        LocalDate date = new java.sql.Date(r.getAnneeUniversitaire().getTime()).toLocalDate();
        return calculerAnneeUniversitaire(date).equals(anneeUniversitaire);
    }

    private long nbReservation(Chambre c, String anneeUniversitaire){
        return c.getReservations().stream()
                .filter(r -> estDeAnnee(r, anneeUniversitaire))
                .count();
    }

    private int capacite(TypeChambre type){
        return switch (type) {
            case SIMPLE -> 1;
            case DOUBLE -> 2;
            case TRIPLE -> 3;
        };
    }
}