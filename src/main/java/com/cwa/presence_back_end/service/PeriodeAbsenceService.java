package com.cwa.presence_back_end.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

import com.cwa.presence_back_end.exception.EmployeIntrouvableException;
import com.cwa.presence_back_end.exception.PeriodeInvalideException;
import com.cwa.presence_back_end.model.Employe;
import com.cwa.presence_back_end.model.PeriodeAbsence;
import com.cwa.presence_back_end.model.Presence;
import com.cwa.presence_back_end.model.StatutValidation;
import com.cwa.presence_back_end.repository.EmployeRepository;
import com.cwa.presence_back_end.repository.PeriodeAbsenceRepository;

@Service
public class PeriodeAbsenceService {

    private static final String justificatif = "Absence injustifiée";
    private final PeriodeAbsenceRepository periodeAbsenceRepository;
    private final EmployeRepository employeRepository;

    public PeriodeAbsenceService(PeriodeAbsenceRepository periodeAbsenceRepository,
            EmployeRepository employeRepository) {
        this.periodeAbsenceRepository = periodeAbsenceRepository;
        this.employeRepository = employeRepository;
    }

    public PeriodeAbsence creerAbsence(String matricule, PeriodeAbsence demande) {
        Optional<Employe> employe = employeRepository.findById(matricule);
        if (employe.isEmpty()) {
            throw new EmployeIntrouvableException(matricule);
        }

        if (demande.getDateDebut().isAfter(demande.getDateFin())) {
            throw new PeriodeInvalideException(demande.getDateDebut(), demande.getDateFin());
        }

        PeriodeAbsence periodeAbsence = new PeriodeAbsence();
        periodeAbsence.setEmploye(employe.get());
        periodeAbsence.setDateDebut(demande.getDateDebut());
        periodeAbsence.setDateFin(demande.getDateFin());
        periodeAbsence.setTypeAbsence(demande.getTypeAbsence());
        periodeAbsence.setJustificatif(demande.getJustificatif());
        periodeAbsence.setStatutValidation(StatutValidation.EN_ATTENTE);

        return periodeAbsenceRepository.save(periodeAbsence);
    }

    public List<Presence> rechercherAbsencesInjustifiees(LocalDate dateDebut, LocalDate dateFin) {
        if (dateDebut.isAfter(dateFin)) {
            throw new PeriodeInvalideException(dateDebut, dateFin);
        }
        return periodeAbsenceRepository.findByPeriodeAbsenceJustificatif(justificatif, dateDebut, dateFin);
    }
}
