package tn.esprit.autoloc.services;

import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.entities.enums.CategorieVehicule;
import java.math.BigDecimal;

import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule vehicule);
    Vehicule modifierVehicule(Vehicule vehicule);
    List<Vehicule> consulterVehicules();
    Vehicule consulterVehiculeById(Long idVehicule);
    void supprimerVehiculeById(Long idVehicule);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    // ===== Atelier 7 – Keywords =====
    // Scénario 1 (déjà présent)
    List<Vehicule> consulterVehiculesParMarque(String marque);

    // Scénario 5
    List<Vehicule> rechercherVehiculesParMarqueContenant(String chaine);

    // Scénario 8
    List<Vehicule> consulterVehiculesTarifSuperieurA(BigDecimal tarif);

    // Scénario 11
    List<Vehicule> consulterVehiculesDisponiblesParMarque(String marque);

    // Scénario 17
    List<Vehicule> consulterVehiculesDisponiblesTriesParTarif();


    // ===== Atelier 8 : JPQL =====
    List<Vehicule> getVehiculesByAgence(Long idAgence);

}