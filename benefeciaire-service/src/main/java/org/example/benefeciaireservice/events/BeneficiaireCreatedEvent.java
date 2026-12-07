package org.example.benefeciaireservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.example.benefeciaireservice.enums.TypePersone;

@AllArgsConstructor
@Getter

public class BeneficiaireCreatedEvent {


    private String id ;
    private String nom;
    private String prenom;
    private String rib;
    private TypePersone type;
}
