package zhr.hamza.Centre_formation.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import zhr.hamza.Centre_formation.Entities.Formation;
import zhr.hamza.Centre_formation.Entities.Participant;

import java.util.List;


public interface ParticipantRepository extends JpaRepository<Participant,Long> {
        List<Participant>findByFormationInscriteId(Long formationId);
}
