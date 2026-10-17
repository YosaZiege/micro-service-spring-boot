package com.school.banque.repositories;

import com.school.banque.entities.Compte;
import com.school.banque.entities.TypeCompte;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class CompteRepositoryTest {

    @Autowired
    private CompteRepository compteRepository;

    @Test
    void testCrudOperations() {
        Compte compte = Compte.builder()
                .solde(9000.0)
                .dateCreation(new Date())
                .type(TypeCompte.EPARGNE)
                .build();

        Compte saved = compteRepository.save(compte);
        assertNotNull(saved.getId());

        Optional<Compte> found = compteRepository.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals(TypeCompte.EPARGNE, found.get().getType());
        assertEquals(9000.0, found.get().getSolde());

        List<Compte> all = compteRepository.findAll();
        assertFalse(all.isEmpty());

        compteRepository.delete(saved);
        assertTrue(compteRepository.findById(saved.getId()).isEmpty());
    }
}
