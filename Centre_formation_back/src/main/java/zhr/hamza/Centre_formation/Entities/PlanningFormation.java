package zhr.hamza.Centre_formation.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@AllArgsConstructor @NoArgsConstructor
public class PlanningFormation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @ManyToOne
    private Formation formation;

    @ManyToOne
    private Utilisateur formateur;

    @ManyToOne
    private Entreprise entreprise;

    @ElementCollection
    private List<String> dates;
}
