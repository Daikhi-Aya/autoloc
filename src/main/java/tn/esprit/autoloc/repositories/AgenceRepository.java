package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.entities.Agence;

import java.util.List;

public interface AgenceRepository extends JpaRepository<Agence, Long> {

    // Scénario 4 : agences situées dans une ville donnée
    List<Agence> findByVille(String ville);

}