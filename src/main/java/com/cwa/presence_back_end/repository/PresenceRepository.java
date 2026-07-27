package com.cwa.presence_back_end.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cwa.presence_back_end.model.Presence;

public interface PresenceRepository extends JpaRepository<Presence, Long> {

    boolean existsByEmployeMatriculeAndDatePresence(String matricule, LocalDate datePresence);

    Optional<Presence> findByEmployeMatriculeAndDatePresence(String matricule, LocalDate datePresence);

    List<Presence> findByEmployeMatriculeAndDatePresenceBetween(String matricule, LocalDate dateDebut,
            LocalDate dateFin);

    List<Presence> findByEmployeServiceCodeServiceAndDatePresenceBetween(String codeService, LocalDate dateDebut,
            LocalDate dateFin);

    List<Presence> findByDatePresence(LocalDate datePresence);

}
