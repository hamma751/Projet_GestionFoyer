package tn.esprim.gestionfoyer.services;

import tn.esprim.gestionfoyer.entities.Universite;

import java.util.List;

public interface IUniversiteService {
    public List<Universite> retrieveAllUniversites();
    public  Universite retrieveUniversite(Long universiteId);
    public Universite addUniversite(Universite u);
    public void removeUniversite(Long universiteId);
    public Universite modifyUniversite(Universite universite);
    public Universite retrieveNomUniversite(String nomUniversite);
    public Universite affecterFoyerAUniversitaire(Long foyerId, String nomUniversite);
    public Universite deaffecterFoyerAUniversite(Long idUniversite);
}
