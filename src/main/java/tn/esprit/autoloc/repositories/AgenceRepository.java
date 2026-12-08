package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.entities.Agence;

import java.util.List;

public interface AgenceRepository extends JpaRepository<Agence, Long> {

    // Scénario 4 (Atelier 7) : agences situées dans une ville donnée
    List<Agence> findByVille(String ville);

    // ===================== Atelier 8 – JPQL =====================

    // Méthode 3 : nombre de véhicules de chaque agence
    @Query("SELECT a.id, a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.id, a.nom")
    List<Object[]> countVehiculesByAgence();
}