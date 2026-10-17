package com.school.banque.web;

import com.school.banque.entities.Compte;
import com.school.banque.entities.TypeCompte;
import org.springframework.data.rest.core.config.Projection;

@Projection(name = "solde", types = Compte.class)
public interface CompteProjection {

    double getSolde();

    TypeCompte getType();
}
