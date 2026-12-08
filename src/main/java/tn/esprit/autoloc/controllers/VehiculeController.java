package tn.esprit.autoloc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.services.IVehiculeService;

import java.util.List;
import java.math.BigDecimal;

import tn.esprit.autoloc.entities.enums.CategorieVehicule;

@RestController
@AllArgsConstructor
@RequestMapping("vehicule")
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @PostMapping
    public Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @PutMapping
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @GetMapping
    public List<Vehicule> getAll() {
        return vehiculeService.consulterVehicules();
    }

    @GetMapping("/getById/{idVehicule}")
    public Vehicule getVehiculeById(@PathVariable Long idVehicule) {
        return vehiculeService.consulterVehiculeById(idVehicule);
    }

    @DeleteMapping("/delete/{idVehicule}")
    public void deleteById(@PathVariable Long idVehicule) {
        vehiculeService.supprimerVehiculeById(idVehicule);
    }

    //affecter et desaffecter
    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }


    // ===================== Atelier 7 – Keywords =====================

    // Scénario 1 (déjà présent)
    // GET http://localhost:8081/vehicule/getByMarque/Kia
    @GetMapping("/getByMarque/{marque}")
    public List<Vehicule> getVehiculesByMarque(@PathVariable String marque) {
        return vehiculeService.consulterVehiculesParMarque(marque);
    }

    // Scénario 5
    // GET http://localhost:8081/vehicule/rechercherMarque?chaine=eug
    @GetMapping("/rechercherMarque")
    public List<Vehicule> rechercherParMarque(@RequestParam String chaine) {
        return vehiculeService.rechercherVehiculesParMarqueContenant(chaine);
    }

    // Scénario 8
    // GET http://localhost:8081/vehicule/tarifSuperieur/100
    @GetMapping("/tarifSuperieur/{tarif}")
    public List<Vehicule> getVehiculesTarifSuperieur(@PathVariable BigDecimal tarif) {
        return vehiculeService.consulterVehiculesTarifSuperieurA(tarif);
    }

    // Scénario 11
    // GET http://localhost:8081/vehicule/disponiblesParMarque/Kia
    @GetMapping("/disponiblesParMarque/{marque}")
    public List<Vehicule> getVehiculesDisponiblesParMarque(@PathVariable String marque) {
        return vehiculeService.consulterVehiculesDisponiblesParMarque(marque);
    }

    // Scénario 17
    // GET http://localhost:8081/vehicule/disponiblesTriesParTarif
    @GetMapping("/disponiblesTriesParTarif")
    public List<Vehicule> getVehiculesDisponiblesTriesParTarif() {
        return vehiculeService.consulterVehiculesDisponiblesTriesParTarif();
    }


    // ===================== Atelier 8 : JPQL =====================

    // méthode 1
    // GET http://localhost:8081/vehicule/getByAgence/3
    @GetMapping("/getByAgence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }
}