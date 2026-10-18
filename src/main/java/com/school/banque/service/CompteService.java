package com.school.banque.service;

import com.school.banque.dto.CompteRequestDTO;
import com.school.banque.dto.CompteResponseDTO;

import java.util.List;

public interface CompteService {

    List<CompteResponseDTO> listComptes();

    CompteResponseDTO getCompte(Long id);

    CompteResponseDTO addCompte(CompteRequestDTO dto);

    CompteResponseDTO updateCompte(Long id, CompteRequestDTO dto);

    void deleteCompte(Long id);
}
