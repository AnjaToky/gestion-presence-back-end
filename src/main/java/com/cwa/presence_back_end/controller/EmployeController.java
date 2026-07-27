package com.cwa.presence_back_end.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cwa.presence_back_end.model.Employe;
import com.cwa.presence_back_end.model.Services;
import com.cwa.presence_back_end.model.StatutEmploye;
import com.cwa.presence_back_end.repository.EmployeRepository;
import com.cwa.presence_back_end.repository.ServicesRepository;

@RestController
@RequestMapping("/api/employes")
public class EmployeController {

    final EmployeRepository employeRepository;
    final ServicesRepository servicesRepository;

    EmployeController(EmployeRepository employeRepository, ServicesRepository servicesRepository) {
        this.employeRepository = employeRepository;
        this.servicesRepository = servicesRepository;
    }

    @GetMapping
    public ResponseEntity<List<Employe>> getAllEmployes() {
        return new ResponseEntity<>(employeRepository.findAll(), HttpStatus.OK);
    }

    @GetMapping("/recherche")
    public ResponseEntity<List<Employe>> rechercherEmployes(
            @RequestParam(required = false, defaultValue = "") String matricule,
            @RequestParam(required = false, defaultValue = "") String nom,
            @RequestParam(required = false, defaultValue = "") String service) {
        List<Employe> resultats = employeRepository
                .findByMatriculeContainingAndNomContainingAndServiceLibelleServiceContaining(matricule, nom, service);
        return new ResponseEntity<>(resultats, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Employe> createEmploye(@RequestBody Employe employe) {
        if (employe.getService() == null || employe.getService().getCodeService() == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        Optional<Services> service = servicesRepository.findById(employe.getService().getCodeService());
        if (service.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        employe.setService(service.get());
        Employe createdEmploye = employeRepository.save(employe);
        return new ResponseEntity<>(createdEmploye, HttpStatus.CREATED);
    }

    @PutMapping("/{matricule}")
    public ResponseEntity<Employe> updateEmployes(@PathVariable String matricule, @RequestBody Employe employes) {

        Optional<Employe> employe = employeRepository.findById(matricule);

        if (employe.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        if (employes.getService() == null || employes.getService().getCodeService() == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        Optional<Services> service = servicesRepository.findById(employes.getService().getCodeService());
        if (service.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        Employe employeExist = employe.get();
        employeExist.setNom(employes.getNom());
        employeExist.setPrenom(employes.getPrenom());
        employeExist.setService(service.get());
        employeExist.setDateEmbauche(employes.getDateEmbauche());
        employeExist.setEmail(employes.getEmail());
        employeExist.setTelephone(employes.getTelephone());
        employeExist.setStatutEmploye(employes.getStatutEmploye());

        Employe updatedEmploye = employeRepository.save(employeExist);
        return new ResponseEntity<>(updatedEmploye, HttpStatus.OK);
    }
    //PATCH /api/employes/{matricule}/statut?statutEmploye=SUSPENDU

    @PatchMapping("/{matricule}/statut")
    public ResponseEntity<Employe> changeStatus(@PathVariable String matricule,
            @RequestParam StatutEmploye statutEmploye) {
        Optional<Employe> employe = employeRepository.findById(matricule);

        if (employe.isPresent()) {
            Employe employeExist = employe.get();
            employeExist.setStatutEmploye(statutEmploye);
            Employe updateStatusEmploye = employeRepository.save(employeExist);
            return new ResponseEntity<>(updateStatusEmploye, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{matricule}")
    public ResponseEntity<Void> deleteEmployer(@PathVariable String matricule) {
        Optional<Employe> employe = employeRepository.findById(matricule);

        if (employe.isPresent()) {
            employeRepository.delete(employe.get());
            return new ResponseEntity<>(HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}