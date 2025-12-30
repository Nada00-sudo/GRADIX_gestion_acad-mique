package com.example.miniprojetgestionacademique.model;

public class cours {
    private int id;
    private Integer code;
    private String intitule;


    public cours() {
    }

    public cours(int id, Integer code, String intitule) {
        this.id = id;
        this.code = code;
        this.intitule = intitule;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getIntitule() {
        return intitule;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }
    @Override
    public String toString() {
        return code + " - " + intitule;
    }
}
