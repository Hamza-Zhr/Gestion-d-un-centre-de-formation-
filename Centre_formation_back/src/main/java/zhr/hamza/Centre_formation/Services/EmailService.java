package zhr.hamza.Centre_formation.Services;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import zhr.hamza.Centre_formation.Entities.Evaluation;
import zhr.hamza.Centre_formation.Entities.Formation;
import zhr.hamza.Centre_formation.Entities.Participant;
import zhr.hamza.Centre_formation.Entities.Utilisateur;
import zhr.hamza.Centre_formation.Repositories.FormationRepository;
import zhr.hamza.Centre_formation.Repositories.ParticipantRepository;
import zhr.hamza.Centre_formation.Repositories.UtilisateurRepository;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private FormationRepository formationRepository;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private ParticipantRepository participantRepository;

    public void sendEmail(String to, String subject, String body) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        message.setFrom("hamza.zouhri1@etu.uae.ac.ma");

        mailSender.send(message);
    }

    public String sendEmailToParticipant(Long formationId, Long formateurId, Long participantId) {

        Formation formation=formationRepository.findById(formationId)
                .orElseThrow(() -> new RuntimeException("Formation introuvable"));

        Participant participant=participantRepository.findById(participantId)
                .orElseThrow(() -> new RuntimeException("Participant introuvable"));

        Utilisateur formateur=utilisateurRepository.findById(formateurId)
                .orElseThrow(() -> new RuntimeException("Formateur introuvable"));

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            String emailBody = "<html><body>Bonjour " + participant.getNom() + ",<br/><br/>" +
                    "Veuillez remplir le formulaire d'évaluation en cliquant sur le lien suivant : " +
                    "<a href='http://localhost:4200/evaluation/" + formation.getId() + "/" + formateur.getId() + "/" + participant.getId() + "'>Formulaire d'évaluation</a>.<br/><br/>" +
                    "Merci.</body></html>";

            helper.setTo(participant.getEmail());
            helper.setSubject("Evaluation de la Formation");
            helper.setText(emailBody, true);
            helper.setFrom("hamza.zouhri1@etu.uae.ac.ma");

            mailSender.send(message);
            return "email envoyé";
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de l'envoi de l'email");
        }

        /*SimpleMailMessage message = new SimpleMailMessage();

        String emailBody = "Bonjour " + participant.getNom() + ",<br/><br/>" +
                "Veuillez remplir le formulaire d'évaluation en cliquant sur le lien suivant : " +
                "<a href='http://localhost:4200/evaluation/"+formation.getId()+"/"+formateur.getId()+"/"+participant.getId()+"'>Formulaire d'évaluation</a>.<br/><br/>" +
                "Merci.";

        message.setTo(participant.getEmail());
        message.setSubject("Evaluation de la Formation");
        message.setText(emailBody);
        message.setFrom("hamza.zouhri1@etu.uae.ac.ma");

        mailSender.send(message);

        return "email envoyer";*/
    }
}
