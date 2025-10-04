package zhr.hamza.Centre_formation.Entities;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ParticipantDTO {

    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private String ville;
    private String email;
    private String telephone;
}
