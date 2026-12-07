package org.example.benefeciaireservice.dtos;

import org.example.benefeciaireservice.enums.TypePersone;

public record AddNewBeneficiaireRequestDTO(
        String nom,
        String prenom,
        String Rib,
        TypePersone type
) {
}
