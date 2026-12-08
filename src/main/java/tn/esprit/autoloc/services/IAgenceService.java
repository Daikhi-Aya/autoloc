package tn.esprit.autoloc.services;

import tn.esprit.autoloc.entities.Agence;

import java.util.List;

public interface IAgenceService {
    Agence ajouterAgence(Agence agence);
    Agence modifierAgence(Agence agence);
    List<Agence> consulterAgences();
    Agence consulterAgenceById(Long idAgence);
    void supprimerAgenceById(Long idAgence);

    Agence ajouterAgenceEtAffecterVehicules(Agence agence);

    List<Agence> consulterAgencesParVille(String ville);

    // ===== Atelier 8 – JPQL =====
    List<Object[]> countVehiculesByAgence();
}