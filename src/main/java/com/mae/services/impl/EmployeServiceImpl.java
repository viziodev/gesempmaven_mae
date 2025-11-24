package com.mae.services.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;

import com.mae.entity.Employe;
import com.mae.repository.EmployeRepository;
import com.mae.services.EmployeService;



public class EmployeServiceImpl implements EmployeService {
    //Couplage Faible
    private EmployeRepository employeRepository;

    //Injection de Dependance
    public EmployeServiceImpl(EmployeRepository employeRepository) {
        this.employeRepository = employeRepository;
    }

    @Override
    public boolean save(Employe employe) {
       try {
            return  this.employeRepository.create(employe)!=null;
       } catch (SQLException e) {
          System.out.println("Probleme de Requete");
       }
       return false;
    }

    @Override
    public Optional<Employe> getByTel(String tel) {
       try {
          return this.employeRepository.read(tel);
       } catch (SQLException e) {
       System.out.println("Probleme de Requete");
        e.printStackTrace();
       }
       return Optional.empty();
    }

    @Override
    public ArrayList<Employe> getAll(int offset,int limit) {
        try {
           return this.employeRepository.read(offset,limit);
        } catch (SQLException e) {
              System.out.println("Probleme de Requete");
                e.printStackTrace();
        }
        return  new ArrayList<Employe>();
    }

    @Override
    public int countEmploye() {
        try {
            return this.employeRepository.count();
        } catch (SQLException e) {
            System.out.println("Probleme de Requete");
            e.printStackTrace();
        }
        return 0;
    }
    
}
