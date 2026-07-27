package com.cwa.presence_back_end.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cwa.presence_back_end.model.PeriodeAbsence;
import com.cwa.presence_back_end.model.Presence;

public interface PeriodeAbsenceRepository extends JpaRepository<PeriodeAbsence, Long> {

     List<Presence> findByPeriodeAbsenceJustificatifBetween(String justificatif, LocalDate dateDebut, LocalDate dateFin);

}
