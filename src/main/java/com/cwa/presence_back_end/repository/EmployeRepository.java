package com.cwa.presence_back_end.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cwa.presence_back_end.model.Employe;

public interface EmployeRepository extends JpaRepository<Employe, String> {

    List<Employe> findByMatriculeContainingAndNomContainingAndServiceLibelleServiceContaining(String nom, String matricule, String libelleService);

}

