package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.entities.Client;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {

    // ===================== Atelier 8 – JPQL =====================

    // Méthode 4 : nombre de réservations effectuées par chaque client
    @Query("SELECT c.id, c.nom, c.prenom, COUNT(r) FROM Client c LEFT JOIN c.reservations r " +
            "GROUP BY c.id, c.nom, c.prenom")
    List<Object[]> countReservationsByClient();
}