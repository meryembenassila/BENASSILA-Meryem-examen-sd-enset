package org.example.benefeciaireservice.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import org.example.benefeciaireservice.enums.TypePersone;

@Getter
@AllArgsConstructor

public class AddBeneficiaireCommand {
    @TargetAggregateIdentifier

    private String id ;
    private String nom;
    private String prenom;
    private String Rib;
    private TypePersone type;
}
