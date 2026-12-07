package org.example.virementservice.query.openfeign;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.example.virementservice.query.entities.Virement;
import org.example.virementservice.query.model.Benefeciaire;
import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "benefeciaire-service")
public interface BenefeciaireRestVirement {

    @CircuitBreaker(name = "virement", fallbackMethod = "getDefaultVirement")
    @GetMapping("/beneficiaires/query/beneficiaires/{id}")
    Benefeciaire getVirementById(@PathVariable("id") String id);

    default Virement getDefaultVirement(String id, Exception e) {
        System.out.println("Feign Error: " + e.getMessage());
        return null;
    }
}
