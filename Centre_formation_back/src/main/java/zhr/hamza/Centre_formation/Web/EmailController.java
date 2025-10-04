package zhr.hamza.Centre_formation.Web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import zhr.hamza.Centre_formation.Entities.Evaluation;
import zhr.hamza.Centre_formation.Services.EmailService;

@RestController
@CrossOrigin("*")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/send-email")
    public String sendEmail(@RequestParam String to,
                            @RequestParam String subject,
                            @RequestParam String body){
        emailService.sendEmail(to,subject,body);
        return "Email envoyé avec succès à "+to;
    }

    /*@GetMapping("/send-email/{formationId}/{formateurId}/{participantId}")
    @PreAuthorize("hasAuthority('SCOPE_ADMIN')")
    public String sendEmail(@PathVariable Long formationId,
                            @PathVariable Long formateurId,
                            @PathVariable Long participantId){
        return emailService.sendEmailToParticipant(formationId,formateurId,participantId);

    }*/

    @GetMapping("/send-email/{formationId}/{formateurId}/{participantId}")
    public ResponseEntity<String> sendEmail(@PathVariable Long formationId,
                                            @PathVariable Long formateurId,
                                            @PathVariable Long participantId) {
        try {
            String message = emailService.sendEmailToParticipant(formationId, formateurId, participantId);
            return ResponseEntity.ok(message); // HTTP 200
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur lors de l'envoi de l'email.");
        }
    }


}
