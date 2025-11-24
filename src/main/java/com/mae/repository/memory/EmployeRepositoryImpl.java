package com.mae.repository.memory;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;

import com.mae.entity.Employe;
import com.mae.repository.EmployeRepository;



public class EmployeRepositoryImpl implements EmployeRepository {
     //Auto Increment
     private static int compteur=0;
    private ArrayList<Employe> employes=new ArrayList<>();

    @Override
    public Employe create(Employe employe) {
         compteur++;
         employe.setId(compteur);
         employes.add(employe);
         return employe;
    }

    @Override
    public Optional<Employe> read(String tel) {
        for(Employe e:this.employes){
            if(e.getTel().compareTo(tel)==0){
                return Optional.of(e);
            }
        }
        return Optional.empty();
    }

    @Override
    public ArrayList<Employe> read() throws SQLException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'read'");
    }

    @Override
    public ArrayList<Employe> read(int offset, int limit) throws SQLException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'read'");
    }

    @Override
    public int count() throws SQLException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'count'");
    }
    
}
