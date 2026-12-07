package org.example.virementservice.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import org.example.virementservice.query.entities.EtatVirement;
import org.example.virementservice.query.entities.TypeVirement;

import java.util.Date;


@Getter
@AllArgsConstructor
public class AddVirementCommand {
    @TargetAggregateIdentifier
    private  String id ;
    private  String Ribdebite ;
    private  double montant ;
    private  String description ;
    private Date date ;
    private TypeVirement typeVirement ;
    private EtatVirement etatVirement;

    private String idbenefeciaire;

}
