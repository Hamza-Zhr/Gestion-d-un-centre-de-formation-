package zhr.hamza.Centre_formation.Services;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import zhr.hamza.Centre_formation.Entities.*;
import zhr.hamza.Centre_formation.Repositories.*;
import zhr.hamza.Centre_formation.Security.SecurityConfig;

import java.time.LocalDate;
import java.util.List;


@Service
@Transactional
@AllArgsConstructor
public class FormationServiceImpl implements FormationService {

    private FormationRepository formationRepository;
    private UtilisateurRepository utilisateurRepository;
    private EntrepriseRepository entrepriseRepository;
    private PlaningFormationRepository planingFormationRepository;
    private ParticipantRepository participantRepository;
    private EvaluationRepository evaluationRepository;
    private CandidatureFormateurRepository candidatureFormateurRepository;
    private SecurityConfig securityConfig;
    private EmailService emailService;

    private JavaMailSender mailSender;
    @Override
    public Formation addFormation(Formation formation) {

        return formationRepository.save(formation);
    }

    @Override
    public Utilisateur addFormateur(Utilisateur utilisateur) {
        Utilisateur utilisateur1=new Utilisateur();

        String hashedPassword =securityConfig.passwordEncoder().encode(utilisateur.getPassword());

        utilisateur1.setNom(utilisateur.getNom());
        utilisateur1.setPrenom(utilisateur.getPrenom());
        utilisateur1.setEmail(utilisateur.getEmail());
        utilisateur1.setPassword(hashedPassword);
        utilisateur1.setRole(Utilisateur.Role.FORMATEUR);
        //utilisateur1.setCompetences(List.of("Java", "Spring", "Hibernate")); // Exemple de compétences
        utilisateur1.setRemarques(utilisateur.getRemarques());

        return utilisateurRepository.save(utilisateur1);
    }

    @Override
    public Utilisateur addAdmin(Utilisateur utilisateur) {
        Utilisateur utilisateur2=new Utilisateur();

        String hashedPassword =securityConfig.passwordEncoder().encode(utilisateur.getPassword());

        utilisateur2.setNom(utilisateur.getNom());
        utilisateur2.setPrenom(utilisateur.getPrenom());
        utilisateur2.setEmail(utilisateur.getEmail());
        utilisateur2.setPassword(hashedPassword);
        utilisateur2.setRole(Utilisateur.Role.ADMIN);
        //utilisateur1.setCompetences(List.of("Java", "Spring", "Hibernate")); // Exemple de compétences
        utilisateur2.setRemarques(utilisateur.getRemarques());

        return utilisateurRepository.save(utilisateur2);
    }

    @Override
    public Utilisateur addAssistant(Utilisateur utilisateur) {
        Utilisateur utilisateur3=new Utilisateur();

        String hashedPassword =securityConfig.passwordEncoder().encode(utilisateur.getPassword());

        utilisateur3.setNom(utilisateur.getNom());
        utilisateur3.setPrenom(utilisateur.getPrenom());
        utilisateur3.setEmail(utilisateur.getEmail());
        utilisateur3.setPassword(hashedPassword);
        utilisateur3.setRole(Utilisateur.Role.ASSISTANT);
        //utilisateur1.setCompetences(List.of("Java", "Spring", "Hibernate")); // Exemple de compétences
        utilisateur3.setRemarques(utilisateur.getRemarques());

        return utilisateurRepository.save(utilisateur3);
    }

    @Override
    public Entreprise addEntreprise(Entreprise entreprise) {

        return entrepriseRepository.save(entreprise);
    }

    @Override
    public List<Entreprise> addListEntreprise(List<Entreprise> entreprises) {

        return entrepriseRepository.saveAll(entreprises);
    }

    @Override
    public PlanningFormation planifierFormation(Long formationId, Long formateurId, Long entrepriseId, List<String> dates) {

        Formation formation = formationRepository.findById(formationId)
                .orElseThrow(() -> new RuntimeException("Formation introuvable"));
        Utilisateur formateur = utilisateurRepository.findById(formateurId)
                .orElseThrow(() -> new RuntimeException("Formateur introuvable"));
        Entreprise entreprise = entrepriseRepository.findById(entrepriseId)
                .orElseThrow(() -> new RuntimeException("Entreprise introuvable"));
        formation.setFormateur(formateur);
        PlanningFormation planning=new PlanningFormation();

        planning.setFormation(formation);
        planning.setFormateur(formateur);
        planning.setEntreprise(entreprise);
        planning.setDates(dates);

        return planingFormationRepository.save(planning);

    }

    @Override
    public Participant addParticipant(Long formationId, ParticipantDTO participantDTO) {
        Formation formation=formationRepository.findById(formationId)
                .orElseThrow(() -> new RuntimeException("Formation introuvable"));

        Participant participant = new Participant();
        participant.setNom(participantDTO.getNom());
        participant.setPrenom(participantDTO.getPrenom());
        participant.setDateNaissance(participantDTO.getDateNaissance());
        participant.setVille(participantDTO.getVille());
        participant.setEmail(participantDTO.getEmail());
        participant.setTelephone(participantDTO.getTelephone());
        participant.setFormationInscrite(formation);


        // Envoi d'un email après l'inscription
        String subject = "Bienvenue à la formation !";
        String body = "Bonjour " + participant.getNom() + ",\n\n" +
                "Vous avez été inscrit(e) avec succès à la formation : Formation " + formation.getTitre() + ".\n\n" +
                "Merci et à bientôt !";

        emailService.sendEmail(participant.getEmail(),subject,body);

        return participantRepository.save(participant);
    }

    @Override
    public Formation affecterFormateur(Long formationId, Long formateurId) {
        Formation formation=formationRepository.findById(formationId)
                .orElseThrow(() -> new RuntimeException("Formation introuvable"));

        Utilisateur formateur = utilisateurRepository.findById(formateurId)
                .orElseThrow(() -> new RuntimeException("Formateur introuvable"));

        if (!formateur.getRole().equals(Utilisateur.Role.FORMATEUR)) {
            throw new RuntimeException("L'utilisateur sélectionné n'est pas un formateur");
        }

        formation.setFormateur(formateur);

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            String emailBody = "<html><body>Bonjour " + formateur.getNom() + " " + formateur.getPrenom() + ",<br/><br/>" +
                    "Vous avez été affecté à la formation : <strong>" + formation.getTitre() + "</strong>.<br/><br/>" +
                    "Merci.</body></html>";

            helper.setTo(formateur.getEmail());
            helper.setSubject("Affectation à une formation");
            helper.setText(emailBody, true); // Le second paramètre `true` indique qu'il s'agit de HTML
            helper.setFrom("hamza.zouhri1@etu.uae.ac.ma");

            mailSender.send(message);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de l'envoi de l'email : " + e.getMessage(), e);
        }
        return formationRepository.save(formation);
    }

    @Override
    public List<Formation> listFormation() {

        return formationRepository.findAll();
    }

    @Override
    public List<Utilisateur> listFormateur() {

        return utilisateurRepository.findByRole(Utilisateur.Role.FORMATEUR);
    }

    @Override
    public List<Entreprise> listEntreprise() {

        return entrepriseRepository.findAll();
    }

    @Override
    public List<Formation> getFormationsFiltrees(String categorie, String ville, LocalDate dateDebut) {
        return formationRepository.findByFiltres(categorie, ville, dateDebut);
    }

    @Override
    public Evaluation addEvaluation(Long formationId,Long formateurId, Long participantId, Evaluation evaluation) {
        Formation formation=formationRepository.findById(formationId)
                .orElseThrow(() -> new RuntimeException("Formation introuvable"));

        Participant participant=participantRepository.findById(participantId)
                .orElseThrow(() -> new RuntimeException("Participant introuvable"));

        Utilisateur formateur=utilisateurRepository.findById(formateurId)
                .orElseThrow(() -> new RuntimeException("Formateur introuvable"));


        evaluation.setFormation(formation);
        evaluation.setFormateur(formateur);
        evaluation.setParticipant(participant);


        return evaluationRepository.save(evaluation);
    }


    @Override
    public List<Evaluation> getEvaluationsByFormation(Long formationId) {
        return evaluationRepository.findByFormationId(formationId);
    }

    @Override
    public List<Evaluation> getEvaluationsByFormateur(Long formationId) {
        return evaluationRepository.findByFormateurId(formationId);
    }

    @Override
    public CandidatureFormateur soumettreCandidature(CandidatureFormateur candidatureFormateur) {
        return candidatureFormateurRepository.save(candidatureFormateur);
    }

    @Override
    public List<Participant> partisipantByFormation(Long formationId) {
        return participantRepository.findByFormationInscriteId(formationId);
    }

    @Override
    public Utilisateur getFormateurById(Long formateurId) {
        return utilisateurRepository.findById(formateurId)
                .orElseThrow(() -> new RuntimeException("Formateur introuvable"));
    }

    @Override
    public List<PlanningFormation> getFormationPlanifier() {
        return planingFormationRepository.findAll() ;
    }

    @Override
    public List<CandidatureFormateur> getCandidat() {
        return candidatureFormateurRepository.findAll();
    }


}
