package com.cwa.presence_back_end.controller;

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
import org.springframework.web.bind.annotation.RestController;

import com.cwa.presence_back_end.model.Services;
import com.cwa.presence_back_end.repository.ServicesRepository;

@RestController
@RequestMapping("/api/services")
public class ServicesController {

    final ServicesRepository servicesRepository;

    public ServicesController(ServicesRepository servicesRepository) {
        this.servicesRepository = servicesRepository;
    }

    @GetMapping
    public ResponseEntity<List<Services>> getAllService() {
        return new ResponseEntity<>(servicesRepository.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{codeService}")
    public ResponseEntity<Services> getServiceByCodeServices(@PathVariable String codeService) {
        Optional<Services> services = servicesRepository.findById(codeService);

        if (services.isPresent()) {
            return new ResponseEntity<>(services.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<Services> createServices(@RequestBody Services services) {
        Services createServices = servicesRepository.save(services);
        return new ResponseEntity<>(createServices, HttpStatus.CREATED);
    }

    @PutMapping("/{codeServices}")
    public ResponseEntity<Services> updateServices(@PathVariable String codeServices, @RequestBody Services services) {
        Optional<Services> service = servicesRepository.findById(codeServices);

        if (service.isPresent()) {
            Services serviceExist = service.get();
            serviceExist.setLibelleService(services.getLibelleService());
            Services updaServices = servicesRepository.save(serviceExist);
            return new ResponseEntity<>(updaServices, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{codeService}")
    ResponseEntity<Void> deleteService(@PathVariable String codeService) {
        Optional<Services> services = servicesRepository.findById(codeService);
        if (services.isPresent()) {
            servicesRepository.delete(services.get());
            return new ResponseEntity<>(HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}
