package zhr.hamza.Centre_formation.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import zhr.hamza.Centre_formation.Entities.Entreprise;
import zhr.hamza.Centre_formation.Entities.Formation;


public interface EntrepriseRepository extends JpaRepository<Entreprise,Long> {

}
