package zhr.hamza.Centre_formation.Services;


import zhr.hamza.Centre_formation.Entities.*;
import zhr.hamza.Centre_formation.Repositories.PlaningFormationRepository;

import java.time.LocalDate;
import java.util.List;


public interface FormationService {

    Formation addFormation(Formation formation);
    Utilisateur addFormateur(Utilisateur utilisateur);

    Utilisateur addAdmin(Utilisateur utilisateur);

    Utilisateur addAssistant(Utilisateur utilisateur);

    Entreprise addEntreprise(Entreprise entreprise);
    List<Entreprise> addListEntreprise(List<Entreprise> entreprises);

    PlanningFormation planifierFormation(Long formationId,Long formateurId,Long entrepriseId,List<String> dates);

    Participant addParticipant(Long formationId,ParticipantDTO participantDTO);

    Formation affecterFormateur(Long formationId,Long formateurId);

    List<Formation> listFormation();
    List<Utilisateur> listFormateur();
    List<Entreprise> listEntreprise();

    List<Formation> getFormationsFiltrees(String categorie,String ville,LocalDate dateDebut);

    Evaluation addEvaluation(Long formationId ,Long formateurId,Long participantId,Evaluation evaluation);


    List<Evaluation> getEvaluationsByFormation(Long formationId);

    List<Evaluation> getEvaluationsByFormateur(Long formationId);

    CandidatureFormateur soumettreCandidature(CandidatureFormateur candidatureFormateur);

    List<Participant>partisipantByFormation(Long formationId);

    Utilisateur getFormateurById(Long formateurId);

    List<PlanningFormation> getFormationPlanifier();

    List<CandidatureFormateur> getCandidat();
}
