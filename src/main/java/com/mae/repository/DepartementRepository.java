package com.mae.repository;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;

import com.mae.entity.Departement;



public interface DepartementRepository {
       boolean create(Departement departement);
       ArrayList<Departement> read()  throws SQLException;
       /*
          Trouve retourne le  departement 
          On ne Trouve pas donc retourn null
        */
        Optional<Departement>read(String nom)  throws SQLException;
        Optional<Departement>read(int id)  throws SQLException;
}
