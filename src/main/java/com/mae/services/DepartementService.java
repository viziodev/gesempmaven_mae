package com.mae.services;

import java.util.ArrayList;
import java.util.Optional;

import com.mae.entity.Departement;



public interface DepartementService {
    public boolean save(Departement departement);
    public ArrayList<Departement> getAll();
    public Optional<Departement> getByNom(String nom);
    public Optional<Departement> getById(int id);
    
}
