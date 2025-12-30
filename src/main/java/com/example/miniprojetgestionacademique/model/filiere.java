package com.example.miniprojetgestionacademique.model;

public class filiere {
    private Integer id;
    private Integer code;
    private String nom;
    private String description;
    public filiere(){}
     public filiere(Integer id, Integer code, String nom, String description){
          this.id=id;
          this.code=code;
          this.nom=nom;
          this.description=description;}
public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public Integer getCode() {return code;}
public void setCode(Integer code){this.code=code;}
public String getNom() {return nom;}
public void setNom(String nom) {this.nom=nom;}
public String getDescription() {return description;}
public void setDescription(String description) {this.description=description;}

};