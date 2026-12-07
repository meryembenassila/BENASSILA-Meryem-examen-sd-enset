package org.example.virementservice.query.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Benefeciaire {
    private String id ;
    private String nom;
    private String prenom;
    private String Rib;
    private TypePersone type;
}
