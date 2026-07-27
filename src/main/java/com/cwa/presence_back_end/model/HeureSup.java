package com.cwa.presence_back_end.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "heure_sup")
public class HeureSup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_heure_sup")
    private Long idHeureSup;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_presence", nullable = false)
    private Presence presence;

    @Column(name = "heure_supplementaire", nullable = false, precision = 5, scale = 2)
    private BigDecimal heureSupplementaire;

    @Enumerated(EnumType.STRING)
    @Column(name = "majoration", nullable = false)
    private Majoration majoration;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut_paiement", nullable = false)
    private StatutPaiement statutPaiement;

    public HeureSup() {
    }

    public Long getIdHeureSup() {
        return idHeureSup;
    }

    public void setIdHeureSup(Long idHeureSup) {
        this.idHeureSup = idHeureSup;
    }

    public Presence getPresence() {
        return presence;
    }

    public void setPresence(Presence presence) {
        this.presence = presence;
    }

    public BigDecimal getHeureSupplementaire() {
        return heureSupplementaire;
    }

    public void setHeureSupplementaire(BigDecimal heureSupplementaire) {
        this.heureSupplementaire = heureSupplementaire;
    }

    public Majoration getMajoration() {
        return majoration;
    }

    public void setMajoration(Majoration majoration) {
        this.majoration = majoration;
    }

    public StatutPaiement getStatutPaiement() {
        return statutPaiement;
    }

    public void setStatutPaiement(StatutPaiement statutPaiement) {
        this.statutPaiement = statutPaiement;
    }
}
