package com.school.banque.dto;

import com.school.banque.entities.TypeCompte;

public record CompteRequestDTO(Double solde, TypeCompte type) {
}
