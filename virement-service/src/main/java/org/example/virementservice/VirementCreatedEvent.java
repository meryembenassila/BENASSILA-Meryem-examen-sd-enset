package org.example.virementservice;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.example.virementservice.query.entities.EtatVirement;
import org.example.virementservice.query.entities.TypeVirement;

import java.util.Date;

@Getter
@AllArgsConstructor
public class VirementCreatedEvent {
    private  String id ;
    private  String ribdebite ;
    private  double montant ;
    private  String description ;
    private Date date ;
    private TypeVirement typeVirement ;
    private EtatVirement etatVirement;

    private String idbenefeciaire;

}
