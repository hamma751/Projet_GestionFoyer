package tn.esprim.gestionfoyer.services;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprim.gestionfoyer.entities.Foyer;
import tn.esprim.gestionfoyer.entities.Universite;
import tn.esprim.gestionfoyer.repositories.FoyerRepository;
import tn.esprim.gestionfoyer.repositories.UniversiteRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class UniversiteServiceImpl implements IUniversiteService {

    private UniversiteRepository universiteRepository;
    private FoyerRepository foyerRepository;
    public List<Universite> retrieveAllUniversites() {
        return universiteRepository.findAll();
    }
    public Universite retrieveUniversite(Long universiteId) {
        return universiteRepository.findById(universiteId).get();
    }
    public Universite retrieveNomUniversite(String nomUniversite) {
        return (Universite) universiteRepository.findByNomUniversite(nomUniversite).get();
    }
    public Universite addUniversite(Universite u) {
        return universiteRepository.save(u);
    }
    public void removeUniversite(Long universiteId) {
        universiteRepository.deleteById(universiteId);
    }
    public Universite modifyUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }
    @Transactional
    @Override
    public Universite affecterFoyerAUniversitaire(Long foyerId, String nomUniversite) {
        Foyer foyer = foyerRepository.findById(foyerId).orElseThrow(() -> new EntityNotFoundException("foyer intouvable ta3 l'ID : "+foyerId));
        Universite universite = universiteRepository.findByNomUniversite(nomUniversite).orElseThrow(() -> new EntityNotFoundException("Universite intouvable ta3 l'ID : "+nomUniversite));
        if(foyer.getUniversite() != null){
            throw new IllegalStateException("foyer"+ foyerId +" deja affecte a une universite");}
        if(universite.getFoyer() != null){
            throw new IllegalStateException("universite"+ nomUniversite +" deja affecte a un foyer");}
        universite.setFoyer(foyer);
        return universite;
    }
    @Transactional
    @Override
    public Universite deaffecterFoyerAUniversite(Long idUniversite) {

        Universite universite = universiteRepository.findById(idUniversite).orElseThrow(() -> new EntityNotFoundException("Universite introuvable de l'id : " + idUniversite));

        if (universite.getFoyer() == null) { throw new IllegalStateException("Cette universite n'est pas affectee a un foyer");}
        universite.setFoyer(null);
        return universite;
    }

}
