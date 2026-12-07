package org.example.benefeciaireservice.command.controllers;


import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.example.benefeciaireservice.command.commands.AddBeneficiaireCommand;
import org.example.benefeciaireservice.dtos.AddNewBeneficiaireRequestDTO;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("beneficiaires/commands")
@Slf4j



public class BeneficiaireController {


    @Autowired
    private CommandGateway commandGateway;
    @Autowired
    private EventStore eventStore;

   
    @PostMapping("/add")
    public CompletableFuture<String> AddNewBeneficiaire(
            @RequestBody AddNewBeneficiaireRequestDTO request) {

        AddBeneficiaireCommand command = new AddBeneficiaireCommand(
                UUID.randomUUID().toString(),
                request.nom(),
                request.prenom(),
                request.Rib(),
                request.type()
        );
        CompletableFuture<String> result = commandGateway.send(command);

        return result;
    }



}
