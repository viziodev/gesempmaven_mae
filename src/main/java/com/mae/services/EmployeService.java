package com.mae.services;

import java.util.ArrayList;
import java.util.Optional;

import com.mae.entity.Employe;



public interface EmployeService {
    boolean save(Employe employe);
    Optional<Employe> getByTel(String tel);
    ArrayList<Employe> getAll(int offset,int limit);
    int countEmploye();
}
