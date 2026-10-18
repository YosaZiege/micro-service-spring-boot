package com.school.banque.web;

import com.school.banque.entities.Compte;
import com.school.banque.entities.TypeCompte;
import com.school.banque.repositories.CompteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.Date;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class CompteGraphqlController {

    private final CompteRepository compteRepository;

    @QueryMapping
    public List<Compte> comptesList() {
        return compteRepository.findAll();
    }

    @QueryMapping
    public Compte compteById(@Argument Long id) {
        return compteRepository.findById(id).orElse(null);
    }

    @MutationMapping
    public Compte addCompte(@Argument Double solde, @Argument TypeCompte type) {
        Compte compte = Compte.builder()
                .solde(solde)
                .dateCreation(new Date())
                .type(type)
                .build();
        return compteRepository.save(compte);
    }

    @MutationMapping
    public Compte updateCompte(@Argument Long id, @Argument Double solde, @Argument TypeCompte type) {
        Compte compte = compteRepository.findById(id).orElse(null);
        if (compte != null) {
            compte.setSolde(solde);
            compte.setType(type);
            return compteRepository.save(compte);
        }
        return null;
    }

    @MutationMapping
    public Boolean deleteCompte(@Argument Long id) {
        compteRepository.deleteById(id);
        return true;
    }
}
