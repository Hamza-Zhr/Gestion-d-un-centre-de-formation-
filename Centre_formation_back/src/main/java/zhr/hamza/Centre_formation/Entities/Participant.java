package zhr.hamza.Centre_formation.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Participant {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private String ville;
    private String email;
    private String telephone;

    @ManyToOne
    private Formation formationInscrite;
}
