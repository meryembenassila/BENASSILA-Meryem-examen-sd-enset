package org.example.benefeciaireservice.query.repositories;

import org.example.benefeciaireservice.query.entities.Beneficiaire;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BenefeciaireRepository extends JpaRepository<Beneficiaire,String> {
}


