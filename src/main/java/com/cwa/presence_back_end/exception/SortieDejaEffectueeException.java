package com.cwa.presence_back_end.exception;

public class SortieDejaEffectueeException extends RuntimeException {

    public SortieDejaEffectueeException(String matricule) {
        super("L'employe " + matricule + " a deja pointe sa sortie aujourd'hui");
    }
}
