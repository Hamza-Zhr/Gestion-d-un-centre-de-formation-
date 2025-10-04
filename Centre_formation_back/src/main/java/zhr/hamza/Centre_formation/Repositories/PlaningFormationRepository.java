package zhr.hamza.Centre_formation.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import zhr.hamza.Centre_formation.Entities.Formation;
import zhr.hamza.Centre_formation.Entities.PlanningFormation;


public interface PlaningFormationRepository extends JpaRepository<PlanningFormation,Long> {

}
