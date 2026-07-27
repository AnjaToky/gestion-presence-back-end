package com.cwa.presence_back_end.exception;

public class PointageDejaEffectueException extends RuntimeException {

    public PointageDejaEffectueException(String matricule) {
        super("L'employe " + matricule + " a deja pointe son entree aujourd'hui");
    }
}
