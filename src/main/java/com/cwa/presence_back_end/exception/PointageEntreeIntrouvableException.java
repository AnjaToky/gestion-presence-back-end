package com.cwa.presence_back_end.exception;

public class PointageEntreeIntrouvableException extends RuntimeException {

    public PointageEntreeIntrouvableException(String matricule) {
        super("Aucun pointage d'entree trouve aujourd'hui pour l'employe " + matricule);
    }
}
