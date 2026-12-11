package tn.esprim.gestionfoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprim.gestionfoyer.entities.Reservation;

import java.util.Date;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation,String> {
    long countByChambreIdChambreAndAnneeUniversitaireBetween(long idChambre, Date debut, Date fin);

    List<Reservation> findByEtudiantsCin(long cin);

    List<Reservation> findByChambreBlocFoyerUniversiteNomUniversiteAndAnneeUniversitaireBetween(String nomUniversite, Date debut, Date fin);
}