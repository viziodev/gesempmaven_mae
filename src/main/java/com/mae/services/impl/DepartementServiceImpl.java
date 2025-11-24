package com.mae.services.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;

import com.mae.entity.Departement;
import com.mae.repository.DepartementRepository;
import com.mae.services.DepartementService;



public class DepartementServiceImpl implements DepartementService {
      //Couplage Faible
      private DepartementRepository departementRepository;
      //Injection de dependance
      public DepartementServiceImpl(DepartementRepository departementRepository) {
        this.departementRepository=departementRepository;
     }


    @Override
    public boolean save(Departement departement) {
        //Recherche
         Optional<Departement> opt=this.getByNom(departement.getNom());
         //J'ai trouve un departement
         if(opt.isPresent()){
           return false;
         }
        return this.departementRepository.create(departement);
    }

    @Override
    public ArrayList<Departement> getAll() {
        try {
                return this.departementRepository.read();
        } catch (SQLException e) {
            System.out.println("Probleme execution de la requete");
        }
        return new ArrayList<>();
    }


    @Override
    public Optional<Departement> getByNom(String nom) {
        try {
          return this.departementRepository.read(nom); 
        } catch (Exception e) {
             System.out.println("Probleme execution de la requete");
        }
        return  Optional.empty();

    }


    @Override
    public Optional<Departement> getById(int id) {
        try {
               return this.departementRepository.read(id);
        } catch (Exception e) {
            System.out.println("Probleme execution de la requete");
        }
           return  Optional.empty();
         
    }

   
    
}
