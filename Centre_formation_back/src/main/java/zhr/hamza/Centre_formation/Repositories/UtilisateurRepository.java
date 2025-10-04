package zhr.hamza.Centre_formation.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import zhr.hamza.Centre_formation.Entities.Formation;
import zhr.hamza.Centre_formation.Entities.Utilisateur;

import java.util.List;


public interface UtilisateurRepository extends JpaRepository<Utilisateur,Long> {

    List<Utilisateur>findByRole(Utilisateur.Role role);

    Utilisateur findByNom(String username);
}
