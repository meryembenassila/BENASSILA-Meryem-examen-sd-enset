package org.example.benefeciaireservice.query.handlers;


import org.axonframework.queryhandling.QueryHandler;

import org.example.benefeciaireservice.query.entities.Beneficiaire;
import org.example.benefeciaireservice.query.queries.GetAllBeneficiaireQuery;
import org.example.benefeciaireservice.query.queries.GetBeneficiaireQuery;
import org.example.benefeciaireservice.query.repositories.BenefeciaireRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class BenefeciaireQueryHandler {

    @Autowired
    BenefeciaireRepository beneficiaireRepository;

    @QueryHandler
    public List<Beneficiaire> on(GetAllBeneficiaireQuery getAllAccountsQuery){
        System.out.println("ffff");
        return beneficiaireRepository.findAll();
    }

    @QueryHandler
    public Beneficiaire on(GetBeneficiaireQuery getBeneficiaireQuery){
        Beneficiaire beneficiaire = beneficiaireRepository.findById(getBeneficiaireQuery.getId()).orElse(null);
        if(beneficiaire == null ) throw new RuntimeException("beneficiaire not found");
        return beneficiaire;
    }
}
