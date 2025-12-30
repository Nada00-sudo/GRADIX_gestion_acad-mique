package com.example.miniprojetgestionacademique.model;

import java.time.LocalDate;

public class dossieradministratif {
    
    private int id;
    private Integer numero_inscription ;
    private LocalDate date_creation;
    private Integer eleve_id;

    // Constructeur vide
    public dossieradministratif() {
    }

    // Constructeur avec paramètres
    public dossieradministratif(int id, Integer numeroInscription, LocalDate dateCreation, Integer eleveId) {
        this.id = id;
        this.numero_inscription = numeroInscription;
        this.date_creation = dateCreation;
        this.eleve_id = eleveId;
    }

    // Getter & Setter id
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Getter & Setter numeroInscription
    public Integer getNumeroInscription() {
        return numero_inscription;
    }

    public void setNumeroInscription(Integer numeroInscription) {
        this.numero_inscription = numeroInscription;
    }

    // Getter & Setter dateCreation
    public LocalDate getDateCreation() {
        return date_creation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.date_creation = dateCreation;
    }

    // Getter & Setter eleveId
    public Integer getEleveId() {
        return eleve_id;
    }

    public void setEleveId(Integer eleveId) {
        this.eleve_id = eleveId;
    }
}
