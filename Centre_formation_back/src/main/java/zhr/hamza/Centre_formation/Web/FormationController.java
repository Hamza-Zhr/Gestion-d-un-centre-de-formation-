package zhr.hamza.Centre_formation.Web;

import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import zhr.hamza.Centre_formation.Entities.*;
import zhr.hamza.Centre_formation.Repositories.EvaluationRepository;
import zhr.hamza.Centre_formation.Services.FormationService;
import java.time.LocalDate;
import java.util.List;

@RestController
@AllArgsConstructor
@CrossOrigin("*")
public class FormationController {

    private FormationService formationService;
    private EvaluationRepository evaluationRepository;


    @PostMapping("/addFormation")
    @PreAuthorize("hasAuthority('SCOPE_ADMIN')")
    public Formation addFormation(@RequestBody Formation formation){

        return formationService.addFormation(formation);
    }

    @PostMapping("/addFormateur")
    @PreAuthorize("hasAuthority('SCOPE_ADMIN')")
    public Utilisateur addFormateur(@RequestBody Utilisateur utilisateur){

        return formationService.addFormateur(utilisateur);
    }

    @PostMapping("/addAdmin")
    public Utilisateur addAdmin(
            @RequestBody Utilisateur utilisateur){

        return formationService.addAdmin(utilisateur);
    }

    @PostMapping("/addAssistant")
    public Utilisateur addAssistant(
            @RequestBody Utilisateur utilisateur){

        return formationService.addAssistant(utilisateur);
    }

    @PostMapping("/addEntreprise")
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_ASSISTANT')")
    public Entreprise addEntreprise(@RequestBody Entreprise entreprise){
        return formationService.addEntreprise(entreprise);
    }

    @PostMapping("/addListEntreprise")
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_ASSISTANT')")
    public List<Entreprise> addListEntreprise(@RequestBody List<Entreprise> entreprises){
        return formationService.addListEntreprise(entreprises);
    }

    @CrossOrigin(origins = "http://localhost:4200")
    @PostMapping("/planning")
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_ASSISTANT')")
    public PlanningFormation planning(
            @RequestParam Long formationId,
            @RequestParam Long formateurId,
            @RequestParam Long entrepriseId,
            @RequestBody List<String> dates){

        return formationService.planifierFormation(formationId,formateurId,entrepriseId,dates);
    }

    @PostMapping("/addParticipant/{formationId}")
    public Participant inscrireParticipant(
            @PathVariable Long formationId,
            @RequestBody ParticipantDTO participantDTO) {

        return formationService.addParticipant(formationId,participantDTO);
    }

    @PostMapping("/affecterFormateur/{formationId}/{formateurId}")
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_ASSISTANT')")
    public Formation affecterFormateur(
            @PathVariable Long formationId,
            @PathVariable Long formateurId) {

        return formationService.affecterFormateur(formationId, formateurId);
    }

    @GetMapping("/listFormation")
    public List<Formation> listFormation(){
        return formationService.listFormation();
    }

    @GetMapping("/listFormateurs")
    public List<Utilisateur> listFormateurs() {
        return formationService.listFormateur();
    }

    @GetMapping("/listEntreprise")
    public List<Entreprise> listEntreprise() {
        return formationService.listEntreprise();
    }

    @GetMapping("/listFormationFiltree")
    public ResponseEntity<List<Formation>> listFormationFiltree(@RequestParam(required = false) String categorie,
                                                @RequestParam(required = false) String ville,
                                                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut){

        List<Formation> formations= formationService.getFormationsFiltrees(categorie, ville, dateDebut);

        return ResponseEntity.ok(formations);
    }

    @PostMapping("/addEvaluation/{formationId}/{formateurId}/{participantId}")
    public Evaluation addEvaluation(@PathVariable Long formationId,
                                    @PathVariable Long formateurId,
                                    @PathVariable Long participantId,
                                    @RequestBody Evaluation evaluation){

        return formationService.addEvaluation(formationId,formateurId, participantId, evaluation);
    }


    @GetMapping("/evaluationByFormation/{formationId}")
    public List<Evaluation> getEvaluationsByFormation(@PathVariable Long formationId){

        return formationService.getEvaluationsByFormation(formationId);
    }

    @GetMapping("/evaluationByFormateur/{formateurId}")
    public List<Evaluation> getEvaluationsByFormateur(@PathVariable Long formateurId){

        return formationService.getEvaluationsByFormateur(formateurId);
    }

    @PostMapping("/inscription")
    public CandidatureFormateur inscrireFormateur(@RequestBody CandidatureFormateur candidatureFormateur){
        return formationService.soumettreCandidature(candidatureFormateur);
    }

    @GetMapping("/participantByFormation/{formationId}")
    public List<Participant> participantsByFormation(@PathVariable Long formationId){
        return formationService.partisipantByFormation(formationId);
    }

    @GetMapping("/formateurById/{formateurId}")
    public Utilisateur getFormateur(@PathVariable Long formateurId){
        return formationService.getFormateurById(formateurId);
    }

    @GetMapping("/planningFormation")
    public List<PlanningFormation> getFormationPlanifier(){
        return formationService.getFormationPlanifier();
    }

    @GetMapping("/candidat")
    public List<CandidatureFormateur> getCandidat(){
        return formationService.getCandidat();
    }


}
