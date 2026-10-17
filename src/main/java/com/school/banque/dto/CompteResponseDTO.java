package com.school.banque.dto;

import com.school.banque.entities.TypeCompte;

import java.util.Date;

public record CompteResponseDTO(Long id, Double solde, Date dateCreation, TypeCompte type) {
}
