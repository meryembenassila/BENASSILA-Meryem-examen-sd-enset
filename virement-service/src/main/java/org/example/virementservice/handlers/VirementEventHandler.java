package org.example.virementservice.handlers;



import org.axonframework.eventhandling.EventHandler;
import org.example.virementservice.VirementCreatedEvent;

import org.example.virementservice.query.entities.Virement;
import org.example.virementservice.query.repositories.VirementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class VirementEventHandler {

    @Autowired
    VirementRepository virementRepository;


    @EventHandler
    public void on(VirementCreatedEvent event){
        Virement virement = new Virement();
        virement.setId(event.getId());
        virement.setMontant(event.getMontant());
        virement.setEtatVirement(event.getEtatVirement());
        virement.setTypeVirement(event.getTypeVirement());
        virement.setDescription(event.getDescription());
        virement.setRibdebite(event.getRibdebite());
        virement.setDate(event.getDate());
        virement.setIdbenefeciaire(event.getIdbenefeciaire());

        virementRepository.save(virement);

    }


}

