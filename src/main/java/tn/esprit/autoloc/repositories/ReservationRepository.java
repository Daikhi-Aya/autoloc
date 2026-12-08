package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;   //Atelier 8
import org.springframework.data.repository.query.Param;   // Atelier 8
import tn.esprit.autoloc.entities.Reservation;

import java.util.List;   // Atelier 8

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // ===================== Atelier 8 – JPQL =====================

    // Méthode 2 : réservations effectuées par un client
    @Query("SELECT r FROM Reservation r JOIN r.client c WHERE c.id = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);
}