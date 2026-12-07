package org.example.virementservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.example.virementservice.query.entities.TypeVirement;
@Getter
@AllArgsConstructor
public class AddNewVirementRequestDTO {

    private  String Ribdebite ;
    private  double montant ;
    private  String description ;
    private TypeVirement typeVirement ;

    private String idbenefeciaire;

}
