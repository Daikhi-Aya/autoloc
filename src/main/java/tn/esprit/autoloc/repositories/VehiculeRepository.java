package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.entities.enums.CategorieVehicule;
import tn.esprit.autoloc.entities.enums.StatutVehicule;
import java.math.BigDecimal;

import org.springframework.data.jpa.repository.Query;  //Atelier 8
import org.springframework.data.repository.query.Param;  // AATELIER 8

import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // ===== Scénario 1 : véhicules ayant une marque précise =====
    // SQL : SELECT * FROM vehicule WHERE marque = ?
    List<Vehicule> findByMarque(String marque);

    // ===== Scénario 5 : véhicules dont la marque CONTIENT une chaîne =====
    // SQL : SELECT * FROM vehicule WHERE UPPER(marque) LIKE UPPER('%chaine%')
    List<Vehicule> findByMarqueContainingIgnoreCase(String chaine);

    // ===== Scénario 8 : véhicules dont le tarif est SUPÉRIEUR à une valeur =====
    // SQL : SELECT * FROM vehicule WHERE tarif_journalier > ?
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // ===== Scénario 11 : véhicules d'une marque ET d'un statut =====
    // SQL : SELECT * FROM vehicule WHERE marque = ? AND statut = ?
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // ===== Scénario 17 : véhicules d'un statut, TRIÉS par tarif croissant =====
    // SQL : SELECT * FROM vehicule WHERE statut = ? ORDER BY tarif_journalier ASC
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // (Déjà dans ton projet : scénarios 2 et 3)
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByStatut(StatutVehicule statut);


    // ===================== Atelier 8 : JPQL =====================

    // méthode 1 : véhicules appartenant à une agence donnée
    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE a.id = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);
}