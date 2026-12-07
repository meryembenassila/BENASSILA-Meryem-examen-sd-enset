package org.example.benefeciaireservice.query.handlers;




import org.axonframework.eventhandling.EventHandler;
import org.example.benefeciaireservice.events.BeneficiaireCreatedEvent;
import org.example.benefeciaireservice.query.entities.Beneficiaire;
import org.example.benefeciaireservice.query.repositories.BenefeciaireRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class BenefeciaireEventHandler {

    @Autowired
    BenefeciaireRepository beneficiaireRepository;


    @EventHandler
    public void on(BeneficiaireCreatedEvent event){
        System.out.println("cccc");
        Beneficiaire beneficiaire = new Beneficiaire();
        beneficiaire.setId(event.getId());
        beneficiaire.setNom(event.getNom());
        beneficiaire.setPrenom(event.getPrenom());
        beneficiaire.setRib(event.getRib());
        beneficiaire.setType(event.getType());
        beneficiaireRepository.save(beneficiaire);

    }






}
