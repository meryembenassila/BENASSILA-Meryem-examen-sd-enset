package org.example.benefeciaireservice.query.controllers;



import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;

import org.example.benefeciaireservice.query.entities.Beneficiaire;
import org.example.benefeciaireservice.query.queries.GetAllBeneficiaireQuery;
import org.example.benefeciaireservice.query.queries.GetBeneficiaireQuery;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("beneficiaires/query")
public class BenefeciaireQueryController {

    @Autowired
    private QueryGateway queryGateway;

  
    @GetMapping("/beneficiaires")
    public CompletableFuture<List<Beneficiaire>> getAllBeneficiaires(){
        CompletableFuture<List<Beneficiaire>> response = queryGateway.query(new GetAllBeneficiaireQuery(), ResponseTypes.multipleInstancesOf(Beneficiaire.class));
        //ResponseTypes.multipleInstancesOf(Beneficiaire.class) : indique à Axon que le résultat attendu est une collection d'objets Beneficiaire.
        return response;
    }


    @GetMapping("/beneficiaires/{id}")
    public CompletableFuture<Beneficiaire> getBeneficiaire(@PathVariable String id){
        CompletableFuture<Beneficiaire> response = queryGateway.query(new GetBeneficiaireQuery(id), ResponseTypes.instanceOf(Beneficiaire.class));
        return response;
    }



}
