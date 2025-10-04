package zhr.hamza.Centre_formation.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Evaluation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @ManyToOne
    private Participant participant;

    @ManyToOne
    private Formation formation;

    @ManyToOne
    private Utilisateur formateur;

    private int notePedagogie;
    private int noteRythme;
    private int noteSupport;
    private int noteMaitrise;
    private String commentaires;

}
