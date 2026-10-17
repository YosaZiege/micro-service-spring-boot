package com.school.banque.mappers;

import com.school.banque.dto.CompteRequestDTO;
import com.school.banque.dto.CompteResponseDTO;
import com.school.banque.entities.Compte;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CompteMapper {

    Compte from(CompteRequestDTO dto);

    CompteResponseDTO from(Compte compte);
}
