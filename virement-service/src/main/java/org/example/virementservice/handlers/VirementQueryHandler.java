package org.example.virementservice.handlers;


import org.axonframework.queryhandling.QueryHandler;

import org.example.virementservice.query.controllers.GetAllVirementQuery;
import org.example.virementservice.query.controllers.GetVirementQuery;
import org.example.virementservice.query.entities.Virement;

import org.example.virementservice.query.model.Benefeciaire;
import org.example.virementservice.query.openfeign.BenefeciaireRestVirement;
import org.example.virementservice.query.repositories.VirementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class VirementQueryHandler {

    @Autowired
    VirementRepository virementRepository;
    @Autowired
    BenefeciaireRestVirement benefeciaireRestVirement;


    @QueryHandler
    public List<Virement> on(GetAllVirementQuery getAllAccountsQuery) {

        List<Virement> virements = virementRepository.findAll();
        virements.forEach(virement -> {
            Benefeciaire benefeciaire = benefeciaireRestVirement.getVirementById(virement.getIdbenefeciaire());
            virement.setBenefeciaire(benefeciaire);
        });
        return virements;
    }

    @QueryHandler
    public Virement on(GetVirementQuery getVirementQuery){
        Virement virement = virementRepository.findById(getVirementQuery.getId()).orElse(null);
        if(virement == null ) throw new RuntimeException("virement not found");
        Benefeciaire benefeciaire = benefeciaireRestVirement.getVirementById(virement.getIdbenefeciaire());
        virement.setBenefeciaire(benefeciaire);
        return virement;
    }
}
