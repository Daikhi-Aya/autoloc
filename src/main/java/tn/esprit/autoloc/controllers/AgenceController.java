package tn.esprit.autoloc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Agence;
import tn.esprit.autoloc.services.IAgenceService;

import java.util.List;


@RestController
@AllArgsConstructor
@RequestMapping("agence")
public class AgenceController {
    private final IAgenceService agenceService;

    @PostMapping
    public Agence addAgence(@RequestBody Agence agence) {
        return agenceService.ajouterAgence(agence);
    }

    @PutMapping
    public Agence updateAgence(@RequestBody Agence agence) {
        return agenceService.modifierAgence(agence);
    }

    @GetMapping
    public List<Agence> getAll() {
        return agenceService.consulterAgences();
    }

    @GetMapping("/getById/{idAgence}")
    public Agence getAgenceById(@PathVariable Long idAgence) {
        return agenceService.consulterAgenceById(idAgence);
    }

    @DeleteMapping("/delete/{idAgence}")
    public void deleteById(@PathVariable Long idAgence) {
        agenceService.supprimerAgenceById(idAgence);
    }

    @PostMapping("/ajouterAgenceEtAffecterVehicules")
    public Agence ajouterAgenceEtAffecterVehicules(@RequestBody Agence agence) {
        return agenceService.ajouterAgenceEtAffecterVehicules(agence);
    }

    // Scénario 4
    @GetMapping("/getByVille/{ville}")
    public List<Agence> getAgencesByVille(@PathVariable String ville) {
        return agenceService.consulterAgencesParVille(ville);
    }

    // ===================== Atelier 8 – JPQL =====================

    // Méthode 3
    // GET http://localhost:8081/agence/countVehicules
    @GetMapping("/countVehicules")
    public List<Object[]> countVehiculesByAgence() {
        return agenceService.countVehiculesByAgence();
    }

}