package zhr.hamza.Centre_formation.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import zhr.hamza.Centre_formation.Entities.Evaluation;
import zhr.hamza.Centre_formation.Entities.Formation;

import java.util.List;


public interface EvaluationRepository extends JpaRepository<Evaluation,Long> {
    List<Evaluation> findByFormationId(Long formationId);
    List<Evaluation> findByFormateurId(Long formateurId);

}
