package com.cwa.presence_back_end.exception;

import java.time.LocalDate;

public class PeriodeInvalideException extends RuntimeException {

    public PeriodeInvalideException(LocalDate dateDebut, LocalDate dateFin) {
        super("Erreur de la date " + dateDebut + " < " + dateFin);
    }

}
