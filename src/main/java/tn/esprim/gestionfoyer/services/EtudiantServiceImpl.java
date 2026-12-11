package tn.esprim.gestionfoyer.services;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprim.gestionfoyer.dto.EtudiantRequestDto;
import tn.esprim.gestionfoyer.dto.EtudiantResponseDto;
import tn.esprim.gestionfoyer.entities.Etudiant;
import tn.esprim.gestionfoyer.mapper.EtudiantMapper;
import tn.esprim.gestionfoyer.repositories.EtudiantRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class EtudiantServiceImpl implements IEtudiantService {
    @Autowired
    private EtudiantRepository etudiantRepository;

    public List<Etudiant> retrieveAllEtudiants() {
        return etudiantRepository.findAll();
    }

    public void removeEtudiant(Long etudiantId) {
        etudiantRepository.deleteById(etudiantId);
    }
    public Etudiant modifyEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }
    @Autowired
    private EtudiantMapper etudiantMapper;
    @Override
    public EtudiantResponseDto retrieveEtudiant(Long etudiantId) {
        Etudiant etudiant = etudiantRepository.findById(etudiantId)
                .orElseThrow(() -> new EntityNotFoundException("Etudiant introuvable : " + etudiantId));
        return etudiantMapper.toResponseDto(etudiant);
    }
    @Override
    public EtudiantResponseDto addEtudiant(EtudiantRequestDto dto) {
        Etudiant etudiant = etudiantMapper.toEntity(dto); // RequestDto ->entité
        Etudiant saved = etudiantRepository.save(etudiant);
        return etudiantMapper.toResponseDto(saved); // entité ->ResponseDto
    }
}
