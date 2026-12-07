package org.example.virementservice.aggregate;


import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.example.virementservice.command.commands.AddVirementCommand;
import org.example.virementservice.query.entities.EtatVirement;
import org.example.virementservice.query.entities.TypeVirement;

import java.util.Date;


@Aggregate
@Slf4j
public class VirementAggregate {
    @AggregateIdentifier
    private  String id ;
    private  String Ribdebite ;
    private  double montant ;
    private  String description ;
    private Date date ;
    private TypeVirement typeVirement ;
    private EtatVirement etatVirement;

    private String idbenefeciaire;



    //pour Axon
    public VirementAggregate(){};


    @CommandHandler
    public VirementAggregate(AddVirementCommand command){ //!!!! initialise l'etat de l'agregat
        System.out.println("VIREMENT HANDLER EXECUTED");
        log.info("############# CommandHandler : AddVirementCommand created ########################## ");
        if(montant>=100){
            AggregateLifecycle.apply(new VirementCreatedEvent(
                    command.getId(),
                    command.getRibdebite(),
                    command.getMontant(),
                    command.getDescription(),
                    command.getDate(),
                    command.getTypeVirement(),
                    command.getEtatVirement(),
                    command.getIdbenefeciaire()

            ));
        }
        else{
            throw  new RuntimeException("montant inferieur a 1000");
        }


    }



    @EventSourcingHandler
    public void on(VirementCreatedEvent event){
        System.out.println("EVENT SOURCING HANDLER EXECUTED");
        log.info("############# EventSourcingHandler : VirementCreatedEvent occured ########################## ");
        this.id = event.getId();
        this.date=event.getDate();
        this.etatVirement=event.getEtatVirement();
        this.Ribdebite= event.getRibdebite();

        this.idbenefeciaire = event.getIdbenefeciaire();
        this.montant = event.getMontant();
        this.description = event.getDescription();
        this.typeVirement=event.getTypeVirement();

    }





}
