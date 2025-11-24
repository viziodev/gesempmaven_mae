package com.mae.repository.memory;

import java.util.ArrayList;
import java.util.Optional;

import com.mae.entity.Departement;
import com.mae.repository.DepartementRepository;



public class DepartementRepositoryImpl implements DepartementRepository {
    //Auto Increment
     private static int compteur=0;
    //In memory 
    private ArrayList<Departement> departements=new ArrayList<>();

    @Override
    public boolean create(Departement departement) {
         compteur++;
          departement.setId(compteur);
          return this.departements.add(departement);
    }
   
    @Override
    public ArrayList<Departement> read() {
        return this.departements;   
    }

    @Override
    public Optional<Departement> read(String nom) {
        for(Departement d:this.departements){
            //compareTo           Bon==bon ==> Faux(!=0)
            //compareToIgnoreCase Bon==bon ==> True(=0)
            if(d.getNom().compareTo(nom)==0){
                return Optional.of(d);
            }
        }
        return Optional.empty();
    }

    @Override
    public Optional<Departement> read(int id) {
       for(Departement d:this.departements){
            if(d.getId()==id){
                return Optional.of(d);
            }
        }
        return Optional.empty();
    }
    
}
