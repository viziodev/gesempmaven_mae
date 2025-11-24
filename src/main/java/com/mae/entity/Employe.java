package com.mae.entity;
public class Employe {
    private int id; //0
    private String nom; //null
    private String tel; //null

    //relations 
    private Specialite specialite; //null
    private Departement departement; //null

    public Employe() {
    }

    public Employe(int id, String nom, String prenom, Specialite specialite, Departement departement) {
        this.id = id;
        this.nom = nom;
        this.specialite = specialite;
        this.departement = departement;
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

    
    public Specialite getSpecialite() {
        return specialite;
    }

    public void setSpecialite(Specialite specialite) {
        this.specialite = specialite;
    }

    public Departement getDepartement() {
        return departement;
    }

    public void setDepartement(Departement departement) {
        this.departement = departement;
    }
    public String getTel() {
        return tel;
    }
    public void setTel(String tel) {
        this.tel = tel;
    }

    @Override
    public String toString() {
        return "Employe [id=" + id + ", nom=" + nom + ", tel=" + tel +  ", departement=" + departement.getNom() + "]";
    }
    
}
