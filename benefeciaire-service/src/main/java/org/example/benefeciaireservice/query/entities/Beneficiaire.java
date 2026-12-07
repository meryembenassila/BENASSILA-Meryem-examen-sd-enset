package org.example.benefeciaireservice.query.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.benefeciaireservice.enums.TypePersone;


@Entity
@AllArgsConstructor
@Data
@NoArgsConstructor

public class Beneficiaire {

@Id
    private String id ;
    private String nom;
    private String prenom;
    private String Rib;
    private TypePersone type;
}
