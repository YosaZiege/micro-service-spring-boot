package com.school.banque.service;

import com.school.banque.dto.CompteRequestDTO;
import com.school.banque.dto.CompteResponseDTO;
import com.school.banque.entities.Compte;
import com.school.banque.mappers.CompteMapper;
import com.school.banque.repositories.CompteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompteServiceImpl implements CompteService {

    private final CompteRepository compteRepository;
    private final CompteMapper compteMapper;

    @Override
    public List<CompteResponseDTO> listComptes() {
        return compteRepository.findAll().stream()
                .map(compteMapper::from)
                .toList();
    }

    @Override
    public CompteResponseDTO getCompte(Long id) {
        return compteMapper.from(findCompte(id));
    }

    @Override
    public CompteResponseDTO addCompte(CompteRequestDTO dto) {
        Compte compte = compteMapper.from(dto);
        return compteMapper.from(compteRepository.save(compte));
    }

    @Override
    public CompteResponseDTO updateCompte(Long id, CompteRequestDTO dto) {
        Compte compte = findCompte(id);
        compte.setSolde(dto.solde());
        compte.setType(dto.type());
        return compteMapper.from(compteRepository.save(compte));
    }

    @Override
    public void deleteCompte(Long id) {
        compteRepository.deleteById(id);
    }

    private Compte findCompte(Long id) {
        return compteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Compte introuvable"));
    }
}
