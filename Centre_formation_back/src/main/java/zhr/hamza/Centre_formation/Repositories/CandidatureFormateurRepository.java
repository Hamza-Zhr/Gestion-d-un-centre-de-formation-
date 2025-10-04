package zhr.hamza.Centre_formation.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import zhr.hamza.Centre_formation.Entities.CandidatureFormateur;
import zhr.hamza.Centre_formation.Entities.Formation;


public interface CandidatureFormateurRepository extends JpaRepository<CandidatureFormateur,Long> {

}
