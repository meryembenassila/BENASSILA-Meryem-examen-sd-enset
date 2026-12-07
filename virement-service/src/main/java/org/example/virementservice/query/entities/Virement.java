package org.example.virementservice.query.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.virementservice.query.model.Benefeciaire;


import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Virement {
    @Id
    private  String id ;
    private  String Ribdebite ;
    private  double montant ;
    private  String description ;
    private Date date ;
    private TypeVirement typeVirement ;
    private  EtatVirement etatVirement;

    private String idbenefeciaire;


    @Transient
    private Benefeciaire benefeciaire;

}
