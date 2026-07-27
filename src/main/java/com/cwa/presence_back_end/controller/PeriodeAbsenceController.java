package com.cwa.presence_back_end.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cwa.presence_back_end.exception.EmployeIntrouvableException;
import com.cwa.presence_back_end.exception.PeriodeInvalideException;
import com.cwa.presence_back_end.model.PeriodeAbsence;
import com.cwa.presence_back_end.model.Presence;
import com.cwa.presence_back_end.repository.PeriodeAbsenceRepository;
import com.cwa.presence_back_end.service.PeriodeAbsenceService;

@RestController
@RequestMapping("/api/absence")
public class PeriodeAbsenceController {

    private final PeriodeAbsenceService periodeAbsenceService;
    private final PeriodeAbsenceRepository periodeAbsenceRepository;

    PeriodeAbsenceController(PeriodeAbsenceService periodeAbsenceService,
            PeriodeAbsenceRepository periodeAbsenceRepository) {
        this.periodeAbsenceRepository = periodeAbsenceRepository;
        this.periodeAbsenceService = periodeAbsenceService;
    }

    @GetMapping
    public ResponseEntity<List<PeriodeAbsence>> findAllAbsence() {
        return new ResponseEntity<>(periodeAbsenceRepository.findAll(), HttpStatus.OK);
    }

    @PostMapping("/{matricule}")
    public ResponseEntity<PeriodeAbsence> createAbsence(@PathVariable String matricule,
            @RequestBody PeriodeAbsence absence) {
        try {
            PeriodeAbsence created = periodeAbsenceService.creerAbsence(matricule, absence);
            return new ResponseEntity<>(created, HttpStatus.CREATED);
        } catch (EmployeIntrouvableException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (PeriodeInvalideException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/absences-injustifiees")
    public ResponseEntity<List<Presence>> rechercheAbsencesInjustifiees(
            @RequestParam LocalDate dateDebut,
            @RequestParam LocalDate dateFin) {
        List<Presence> absences = periodeAbsenceService.rechercherAbsencesInjustifiees(dateDebut, dateFin);
        return new ResponseEntity<>(absences, HttpStatus.OK);
    }
}
