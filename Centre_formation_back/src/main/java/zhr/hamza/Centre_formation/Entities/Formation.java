package zhr.hamza.Centre_formation.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor @NoArgsConstructor
public class Formation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String titre;
    private String description;
    private String objectifs;
    private String programme;
    private int dureeHeures;
    private double cout;
    private String categorie;
    private String ville;
    private LocalDate dateDebut;
    private LocalDate dateFin;

    @ManyToOne
    private Utilisateur formateur;
}
