package com.mae.repository.bd;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;

import com.mae.core.db.Database;
import com.mae.entity.Departement;
import com.mae.repository.DepartementRepository;

  public class DepartementRepositoryImpl implements DepartementRepository {
    private Database database;
    public DepartementRepositoryImpl(Database database) {
    this.database = database;
    this.database.openConnexion();
  }
    @Override
    public boolean create(Departement departement) {
                  // 1. Charger le driver (facultatif depuis JDBC 4)
                           Connection conn= database.getConnection() ;
                             PreparedStatement ps;
                             int result=0;
                            try {
                               ps = conn.prepareStatement("insert into departements (name) values (?)");
                               ps.setString(1, departement.getNom());
                               result= ps.executeUpdate();
                             return result>0;
                            } catch (SQLException e) {
                            // TODO Auto-generated catch block
                            e.printStackTrace();
                            }
                             return false;
       }

    @Override
    public ArrayList<Departement> read() throws SQLException {
                Connection conn=  database.getConnection() ; 
                PreparedStatement ps=conn.prepareStatement("select * from departements");
                ResultSet rs=  ps.executeQuery();
                return fetchAll(rs);
    }

    @Override
    public Optional<Departement> read(String nom) throws SQLException {
                                 Connection conn=    database.getConnection() ;
                                 PreparedStatement ps=conn.prepareStatement("select * from departements where name like  ?");
                                 ps.setString(1, nom);
                                 ResultSet rs=  ps.executeQuery();
                               return fetch(rs);  
    }

    @Override
    public Optional<Departement> read(int id) throws SQLException {
           Connection conn=  database.getConnection() ;
           PreparedStatement ps=conn.prepareStatement("select * from departements where id = ?");
           ps.setInt(1, id);
           ResultSet rs=  ps.executeQuery();
          return fetch(rs);                              
    }
    

    public Optional<Departement> fetch( ResultSet rs) throws SQLException{
                                Departement dept=null;
                                if (rs.next()) {
                                    dept=new Departement();
                                     dept.setId(rs.getInt("id"));
                                     dept.setNom(rs.getString("name"));
                                }
                               return dept!=null? Optional.of(dept): Optional.empty();
    }

    public ArrayList<Departement> fetchAll( ResultSet rs) throws SQLException{
                            ArrayList<Departement> departements=new ArrayList<>();
                                 while (rs.next()) {
                                    Departement dept=new Departement(); 
                                    dept.setId(rs.getInt("id"));
                                    dept.setNom(rs.getString("name"));
                                    departements.add(dept);
                         }
                     return departements;
                              
        }
    
}
