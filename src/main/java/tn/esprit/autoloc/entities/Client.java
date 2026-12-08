package tn.esprit.autoloc.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import com.fasterxml.jackson.annotation.JsonIgnore;  // Atelier 8
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;  // Atelier 8

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)//pour nest pas cree private pour chaque attrébut
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})      // Atelier 8
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String nom;
    String prenom;
    String email;
    String telephone;
    String numPermis;
    LocalDate dateInscription;

    // 1 Client -> N Reservation (cote inverse, cascade PERSIST demande par l'etude de cas)
    @JsonIgnore  // Atelier 8
    @OneToMany(mappedBy = "client", cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
    List<Reservation> reservations = new ArrayList<>();
}