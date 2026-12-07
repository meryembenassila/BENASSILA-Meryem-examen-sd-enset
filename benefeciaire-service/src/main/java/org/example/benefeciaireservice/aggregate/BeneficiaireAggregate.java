package org.example.benefeciaireservice.aggregate;


import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.example.benefeciaireservice.command.commands.AddBeneficiaireCommand;
import org.example.benefeciaireservice.enums.TypePersone;
import org.example.benefeciaireservice.events.BeneficiaireCreatedEvent;


@Aggregate
@Slf4j
public class BeneficiaireAggregate {
    @AggregateIdentifier


    private String id ;
    private String nom;
    private String prenom;
    private String Rib;
    private TypePersone type;


    //pour Axon
    public BeneficiaireAggregate(){};


    @CommandHandler
    public BeneficiaireAggregate(AddBeneficiaireCommand command){
        System.out.println("BENEFICIAIRE HANDLER EXECUTED");
        log.info("############# CommandHandler : AddBeneficiaireCommand created ########################## ");
        if(command.getRib()!=null && command.getRib().length()==24){
            AggregateLifecycle.apply(new BeneficiaireCreatedEvent(
                    command.getId(),
                    command.getNom(),
                    command.getPrenom(),
                    command.getRib(),
                    command.getType()

            ));
        }else {
            throw new RuntimeException("Rib not valid");
        }



    }



    @EventSourcingHandler
    public void on(BeneficiaireCreatedEvent event){
        System.out.println("EVENT SOURCING HANDLER EXECUTED");
        log.info("############# EventSourcingHandler : BeneficiaireCreatedEvent occured ########################## ");
        this.id = event.getId();
        this.nom = event.getNom();
        this.prenom = event.getPrenom();
        this.Rib = event.getRib();
        this.type = event.getType();

    }




}
