package tn.esprim.gestionfoyer.services;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprim.gestionfoyer.entities.Bloc;
import tn.esprim.gestionfoyer.entities.Chambre;
import tn.esprim.gestionfoyer.repositories.BlocRepository;
import tn.esprim.gestionfoyer.repositories.ChambreRepository;

import java.util.LinkedHashSet;
import java.util.List;
@Slf4j
@Service
@AllArgsConstructor
public class BlocServiceImpl implements IBlocService {
    @Autowired
    private BlocRepository blocRepository;
    private ChambreRepository chambreRepository;

    public List<Bloc> retrieveAllBlocs() {
        return blocRepository.findAll();
    }
    public Bloc retrieveBloc(Long blocId) {
        return blocRepository.findById(blocId).get();
    }
    public Bloc addBloc(Bloc b) {
        return blocRepository.save(b);
    }
    public void removeBloc(Long blocId) {
        blocRepository.deleteById(blocId);
    }
    public Bloc modifyBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }
    @Transactional
    @Override
    public Bloc affecterChambresABloc(List<Long> numChambre, Long idBloc) {

        Bloc bloc = blocRepository.findById(idBloc)
                .orElseThrow(() -> new EntityNotFoundException("Bloc introuvable avec l'id : " + idBloc));

        List<Chambre> chambres = chambreRepository.findAllByNumeroChambreIn(numChambre);

        if (chambres.size() != new LinkedHashSet<>(numChambre).size()) {throw new EntityNotFoundException("Une ou plusieurs chambres n'existent pas");}

        for (Chambre chambre : chambres) {

            if (chambre.getBloc() != null && !chambre.getBloc().equals(idBloc)) {
                throw new IllegalStateException("La chambre " + chambre.getNumeroChambre() + " est déjà affectée à un bloc");
            }

        }

        for (Chambre chambre : chambres) {chambre.setBloc(bloc);}


        return bloc;
    }
    @Scheduled(cron = "*/10 * * * * *")
    public void listeChambresParBloc(){
        List<Bloc> blocs=blocRepository.findAll();
        if (!blocs.isEmpty()){
            for (Bloc bloc : blocs){
                log.info("Bloc => "+ bloc.getNomBloc()+ " ayant une capacite "+ bloc.getCapaciteBloc());
                if (bloc.getChambres()==null || bloc.getChambres().isEmpty()){
                    log.info("Pas de chambre disponible dans ce bloc");
                }
                else {
                    bloc.getChambres().forEach(chambre -> {log.info("numChambre : "+ chambre.getNumeroChambre() + "type: "+chambre.getTypeC());
                });}
            }
            log.info("******************************************");
        }
        else
            log.info("Aucune bloc enregistre dans la base de donnees");
    }



}
