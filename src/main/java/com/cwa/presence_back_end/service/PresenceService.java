package com.cwa.presence_back_end.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cwa.presence_back_end.exception.EmployeIntrouvableException;
import com.cwa.presence_back_end.exception.PeriodeInvalideException;
import com.cwa.presence_back_end.exception.PointageDejaEffectueException;
import com.cwa.presence_back_end.exception.PointageEntreeIntrouvableException;
import com.cwa.presence_back_end.exception.SortieDejaEffectueeException;
import com.cwa.presence_back_end.model.Employe;
import com.cwa.presence_back_end.model.Presence;
import com.cwa.presence_back_end.repository.EmployeRepository;
import com.cwa.presence_back_end.repository.PresenceRepository;

@Service
public class PresenceService {

   

    private final PresenceRepository presenceRepository;
    private final EmployeRepository employeRepository;

    public PresenceService(PresenceRepository presenceRepository, EmployeRepository employeRepository) {
        this.presenceRepository = presenceRepository;
        this.employeRepository = employeRepository;
    }

    public Presence pointerEntree(String matricule) {
        Optional<Employe> employe = employeRepository.findById(matricule);
        if (employe.isEmpty()) {
            throw new EmployeIntrouvableException(matricule);
        }

        LocalDate aujourdHui = LocalDate.now();
        if (presenceRepository.existsByEmployeMatriculeAndDatePresence(matricule, aujourdHui)) {
            throw new PointageDejaEffectueException(matricule);
        }

        Presence presence = new Presence();
        presence.setEmploye(employe.get());
        presence.setDatePresence(aujourdHui);
        presence.setHeureEntree(LocalTime.now());
        presence.setDateValidation(aujourdHui);

        return presenceRepository.save(presence);
    }

    public Presence pointerSortie(String matricule) {
        Optional<Employe> employe = employeRepository.findById(matricule);
        if (employe.isEmpty()) {
            throw new EmployeIntrouvableException(matricule);
        }

        LocalDate aujourdHui = LocalDate.now();
        Optional<Presence> presence = presenceRepository.findByEmployeMatriculeAndDatePresence(matricule, aujourdHui);
        if (presence.isEmpty()) {
            throw new PointageEntreeIntrouvableException(matricule);
        }

        Presence presenceExistante = presence.get();
        if (presenceExistante.getHeureSortie() != null) {
            throw new SortieDejaEffectueeException(matricule);
        }

        presenceExistante.setHeureSortie(LocalTime.now());
        return presenceRepository.save(presenceExistante);
    }

    public List<Presence> rechercherParEmploye(String matricule, LocalDate dateDebut, LocalDate dateFin) {
        if (dateDebut.isAfter(dateFin)) {
            throw new PeriodeInvalideException(dateDebut, dateFin);
        }
        return presenceRepository.findByEmployeMatriculeAndDatePresenceBetween(matricule, dateDebut, dateFin);
    }

    public List<Presence> rechercherParDate(LocalDate date) {
        return presenceRepository.findByDatePresence(date);
    }

  

}