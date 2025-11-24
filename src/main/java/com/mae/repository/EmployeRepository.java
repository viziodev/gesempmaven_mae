package com.mae.repository;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;

import com.mae.entity.Employe;



public interface EmployeRepository {
   Employe create(Employe employe) throws SQLException;
   Optional<Employe> read(String tel) throws SQLException;
   ArrayList<Employe> read() throws SQLException;
   ArrayList<Employe> read(int offset,int limit) throws SQLException;
   int count() throws SQLException;
}
