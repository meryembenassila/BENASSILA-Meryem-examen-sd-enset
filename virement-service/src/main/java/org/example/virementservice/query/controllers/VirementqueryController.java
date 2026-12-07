package org.example.virementservice.query.controllers;



import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.example.virementservice.query.entities.Virement;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("virements/query")
public class VirementqueryController {

    @Autowired
    private QueryGateway queryGateway;


    @GetMapping("/virements")
    public CompletableFuture<List<Virement>> getAllVirements(){
        CompletableFuture<List<Virement>> response = queryGateway.query(new GetAllVirementQuery(), ResponseTypes.multipleInstancesOf(Virement.class));
        //ResponseTypes.multipleInstancesOf(Virement.class) : indique à Axon que le résultat attendu est une collection d'objets Virement.
        return response;
    }


    @GetMapping("/virements/{id}")
    public CompletableFuture<Virement> getVirement(@PathVariable String id){
        CompletableFuture<Virement> response = queryGateway.query(new GetVirementQuery(id), ResponseTypes.instanceOf(Virement.class));
        return response;
    }



}
