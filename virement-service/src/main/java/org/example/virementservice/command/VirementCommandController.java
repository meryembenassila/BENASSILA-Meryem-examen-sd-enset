package org.example.virementservice.command;


import lombok.extern.slf4j.Slf4j;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.example.virementservice.command.commands.AddVirementCommand;
import org.example.virementservice.dtos.AddNewVirementRequestDTO;
import org.example.virementservice.query.entities.EtatVirement;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/virements/commands")
@Slf4j



public class VirementCommandController {


    @Autowired
    private CommandGateway commandGateway;
    @Autowired
    private EventStore eventStore;


    @PostMapping("/add")
    public CompletableFuture<String> AddNewVirement(
            @RequestBody AddNewVirementRequestDTO request) {

        AddVirementCommand command = new AddVirementCommand(
                UUID.randomUUID().toString(),
                request.getRibdebite(),
                request.getMontant(),
                request.getDescription(),
                new Date(),
                request.getTypeVirement(),
                EtatVirement.Pending,
                request.getIdbenefeciaire()
        );
        CompletableFuture<String> result = commandGateway.send(command);

        return result;
    }


}
