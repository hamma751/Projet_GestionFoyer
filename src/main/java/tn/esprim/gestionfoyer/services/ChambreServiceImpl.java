package tn.esprim.gestionfoyer.services;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tn.esprim.gestionfoyer.entities.Chambre;
import tn.esprim.gestionfoyer.entities.TypeChambre;
import tn.esprim.gestionfoyer.repositories.ChambreRepository;
import tn.esprim.gestionfoyer.repositories.ReservationRepository;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
@Slf4j
@Service
@AllArgsConstructor
public class ChambreServiceImpl implements IChambreService {
    @Autowired
    private ChambreRepository chambreRepository;
    @Autowired
    private ReservationRepository reservationRepository;

    public List<Chambre> retrieveAllChambres() {
        return chambreRepository.findAll();
    }
    public Chambre retrieveChambre(Long chambreId) {
        return chambreRepository.findById(chambreId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Chambre not found with id: " + chambreId));
    }
    public Chambre addChambre(Chambre c) {
        return chambreRepository.save(c);
    }
    public void removeChambre(Long chambreId) {
        chambreRepository.deleteById(chambreId);
    }
    public Chambre modifyChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }
    public List<Chambre> getChambresParNomUniversite(String nomUniversite){
        return chambreRepository.trouverChambreParNomUniversite(nomUniversite);
    }
    @Override
    @Scheduled(cron = "*/10 * * * * *")
    public void nbPlacesDisponibleParChambreAnneeEnCours() {
        // Année universitaire en cours : du 1er septembre au 31 août
        LocalDate aujourdhui = LocalDate.now();
        int annee = aujourdhui.getMonthValue() >= 9 ? aujourdhui.getYear() : aujourdhui.getYear() - 1;
        Date debut = Timestamp.valueOf(LocalDate.of(annee, 9, 1).atStartOfDay());
        Date fin = Timestamp.valueOf(LocalDate.of(annee + 1, 8, 31).atTime(23, 59, 59));

        for (Chambre chambre : chambreRepository.findAll()) {
            if (chambre.getTypeC() == null) {
                continue;
            }
            int capacite = switch (chambre.getTypeC()) {
                case SIMPLE -> 1;
                case DOUBLE -> 2;
                case TRIPLE -> 3;
            };
            long places = capacite - reservationRepository.countByChambreIdChambreAndAnneeUniversitaireBetween(chambre.getIdChambre(), debut, fin);
            if (places <= 0) {
                log.info("La chambre "+chambre.getTypeC()+" "+chambre.getNumeroChambre()+" est complete");
            } else {
                log.info("Le nombre de place disponible pour la chambre "+chambre.getTypeC()+" "+chambre.getNumeroChambre()+" est "+places);
            }
        }
    }
    @Override
    @Scheduled(cron = "*/10 * * * * *")
    public void pourcentageChambreParTypeChambre() {
        long total = chambreRepository.count();
        log.info("Nombre total des chambre: "+ total);
        for (TypeChambre type : TypeChambre.values()) {
            double pourcentage = total == 0 ? 0 : chambreRepository.countByTypeC(type) * 100.0 / total;
            log.info("Le pourcentage des chambres pour le type "+type+" est égale à "+pourcentage);
        }
    }
    @Override
    @Transactional
    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(String nomUniversite, TypeChambre type) {
        LocalDate now = LocalDate.now();
        int annee = now.getMonthValue() >= 9 ? now.getYear() : now.getYear() - 1;
        Date debut = Timestamp.valueOf(LocalDate.of(annee, 9, 1).atStartOfDay());
        Date fin = Timestamp.valueOf(LocalDate.of(annee + 1, 8, 31).atTime(23, 59, 59));

        return chambreRepository.trouverChambreParNomUniversite(nomUniversite).stream()
                .filter(c -> c.getTypeC() == type)
                .filter(c -> c.getReservations().stream().noneMatch(r ->
                        r.isEstValide() && r.getAnneeUniversitaire() != null
                                && !r.getAnneeUniversitaire().before(debut)
                                && !r.getAnneeUniversitaire().after(fin)))
                .toList();
    }
}
