package com.example.miniprojetgestionacademique.model;

public class eleve {
     private int id;
    private String matricule;
    private String nom;
    private String prenom;
    private String email;

    private int filiere_id;     

    public eleve() {
    }

    public eleve(String matricule, String nom, String prenom, String email, int filiereId) {
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.filiere_id = filiereId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getFiliereId() {
        return filiere_id;
    }

    public void setFiliereId(int filiereId) {
        this.filiere_id = filiereId;
    }

}
