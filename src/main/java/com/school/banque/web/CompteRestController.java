package com.school.banque.web;

import com.school.banque.dto.CompteRequestDTO;
import com.school.banque.dto.CompteResponseDTO;
import com.school.banque.service.CompteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/banque")
@RequiredArgsConstructor
public class CompteRestController {

    private final CompteService compteService;

    @GetMapping("/comptes")
    public List<CompteResponseDTO> comptes() {
        return compteService.listComptes();
    }

    @GetMapping("/comptes/{id}")
    public CompteResponseDTO compte(@PathVariable Long id) {
        return compteService.getCompte(id);
    }

    @PostMapping("/comptes")
    public CompteResponseDTO save(@RequestBody CompteRequestDTO dto) {
        return compteService.addCompte(dto);
    }

    @PutMapping("/comptes/{id}")
    public CompteResponseDTO update(@PathVariable Long id, @RequestBody CompteRequestDTO dto) {
        return compteService.updateCompte(id, dto);
    }

    @DeleteMapping("/comptes/{id}")
    public void delete(@PathVariable Long id) {
        compteService.deleteCompte(id);
    }
}
