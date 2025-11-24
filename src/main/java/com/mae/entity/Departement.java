package com.mae.entity;

import java.util.ArrayList;

public class Departement {
    private int id;  //0
    private String nom;//null

    //relations
    private ArrayList<Employe> employes=new ArrayList<>(); //null

    public Departement(int id) {
        this.id = id;
    }
    public ArrayList<Employe> getEmployes() {
        return employes;
    }
    public void addEmploye(Employe employe) {
        this.employes.add(employe);
    }



    public Departement() {
    }


    public Departement(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
}
