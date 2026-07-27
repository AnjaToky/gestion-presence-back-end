package com.cwa.presence_back_end.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cwa.presence_back_end.exception.EmployeIntrouvableException;
import com.cwa.presence_back_end.exception.PointageDejaEffectueException;
import com.cwa.presence_back_end.exception.PointageEntreeIntrouvableException;
import com.cwa.presence_back_end.exception.SortieDejaEffectueeException;
import com.cwa.presence_back_end.model.Presence;
import com.cwa.presence_back_end.repository.PresenceRepository;
import com.cwa.presence_back_end.service.PresenceService;

@RestController
@RequestMapping("/api/presences")
public class PresenceController {

    private final PresenceService presenceService;
    private final PresenceRepository presenceRepository;

    public PresenceController(PresenceService presenceService, PresenceRepository presenceRepository) {
        this.presenceService = presenceService;
        this.presenceRepository = presenceRepository;

    }

    @PostMapping("/entree/{matricule}")
    public ResponseEntity<Presence> pointageEntree(@PathVariable String matricule) {
        try {
            Presence presence = presenceService.pointerEntree(matricule);
            return new ResponseEntity<>(presence, HttpStatus.CREATED);
        } catch (EmployeIntrouvableException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (PointageDejaEffectueException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }

    @PostMapping("/sortie/{matricule}")
    public ResponseEntity<Presence> pointageSortie(@PathVariable String matricule) {
        try {
            Presence presence = presenceService.pointerSortie(matricule);
            return new ResponseEntity<>(presence, HttpStatus.OK);
        } catch (EmployeIntrouvableException | PointageEntreeIntrouvableException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (SortieDejaEffectueeException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }

    @PutMapping("/{idPresence}")
    public ResponseEntity<Presence> modificationPresences(@RequestBody Presence presence,
            @PathVariable Long idPresence) {

        Optional<Presence> presences = presenceRepository.findById(idPresence);
        if (presences.isPresent()) {
            Presence presenceExist = presences.get();
            presenceExist.setTypeJournee(presence.getTypeJournee());
            presenceExist.setHeureEntree(presence.getHeureEntree());
            presenceExist.setHeureSortie(presence.getHeureSortie());
            Presence presenceUpdate = presenceRepository.save(presenceExist);
            return new ResponseEntity<>(presenceUpdate, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{idPresence}")
    public ResponseEntity<Void> deletePresence(@PathVariable Long idPresence) {
        Optional<Presence> presence = presenceRepository.findById(idPresence);

        if (presence.isPresent()) {
            presenceRepository.delete(presence.get());
            return new ResponseEntity<>(HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping
    public ResponseEntity<List<Presence>> getAllPresence() {

        return new ResponseEntity<>(presenceRepository.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{matricule}")
    public ResponseEntity<List<Presence>> rechercheParEmploye(
            @PathVariable String matricule,
            @RequestParam LocalDate dateDebut,
            @RequestParam LocalDate dateFin) {

        List<Presence> presenceEmploye = presenceRepository.findByEmployeMatriculeAndDatePresenceBetween(
                matricule,
                dateDebut,
                dateFin);

        return new ResponseEntity<>(presenceEmploye, HttpStatus.OK);

    }

    @GetMapping("/service/{codeService}")
    public ResponseEntity<List<Presence>> rechercheParService(@PathVariable String codeService,
            @RequestParam LocalDate dateDebut, @RequestParam LocalDate dateFin) {
        List<Presence> presenceCodeService = presenceRepository
                .findByEmployeServiceCodeServiceAndDatePresenceBetween(codeService, dateDebut, dateFin);
        return new ResponseEntity<>(presenceCodeService, HttpStatus.OK);
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<List<Presence>> rechercheParDate(@PathVariable LocalDate date) {
        List<Presence> presence = presenceService.rechercherParDate(date);
        return new ResponseEntity<>(presence, HttpStatus.OK);
    }

}
