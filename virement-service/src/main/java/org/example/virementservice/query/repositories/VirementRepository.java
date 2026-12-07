package org.example.virementservice.query.repositories;

import org.example.virementservice.query.entities.Virement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VirementRepository extends JpaRepository<Virement , String> {
}
