package com.cwa.presence_back_end.exception;

public class EmployeIntrouvableException extends RuntimeException {

    public EmployeIntrouvableException(String matricule) {
        super("Aucun employe trouve avec le matricule " + matricule);
    }
}
