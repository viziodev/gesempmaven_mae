package com.mae.repository.bd;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Optional;

import com.mae.core.db.Database;
import com.mae.entity.Departement;
import com.mae.entity.Employe;
import com.mae.repository.EmployeRepository;




public class EmployeRepositoryImpl implements EmployeRepository {

     private Database database;
      public EmployeRepositoryImpl(Database database) {
          this.database = database;
          this.database.openConnexion();
       }
    @Override
    public  Employe  create(Employe employe) throws SQLException {
                               Connection conn= database.getConnection() ;
                               PreparedStatement ps;
                               ps = conn.prepareStatement("INSERT INTO `employe` ( `nom_complet`, `telephone`, `departement_id`) VALUES (?, ?, ?);",Statement.RETURN_GENERATED_KEYS);
                               ps.setString(1, employe.getNom());
                               ps.setString(2, employe.getTel());
                               ps.setInt(3, employe.getDepartement().getId());
                               ps.executeUpdate();
                               //Recuperer le dernier Id Genere
                                try (ResultSet rs = ps.getGeneratedKeys()) {
                                    if (rs.next()) {
                                        int lastInsertId=rs.getInt(1);
                                        employe.setId(lastInsertId);
                                        return employe; 
                                    }
                             }
                    return null;    
                               
    }

    @Override
    public Optional<Employe> read(String tel) throws SQLException {
            Connection conn=    database.getConnection() ;
            PreparedStatement ps=conn.prepareStatement(" SELECT e.id ,e.nom_complet,e.telephone,d.id as deptId,d.name FROM `employe` e INNER JOIN departements d On e.departement_id=d.id where telephone like  ?");
             ps.setString(1, tel);
            ResultSet rs=  ps.executeQuery();
            return fetch(rs);  
    }

    public Optional<Employe> fetch( ResultSet rs) throws SQLException{
                                Employe emp=null;
                                if (rs.next()) {
                                      emp=new Employe();
                                      emp.setId(rs.getInt("id"));
                                      emp.setNom(rs.getString("nom_complet"));
                                      emp.setTel(rs.getString("telephone"));
                                      emp.setDepartement(new Departement(rs.getInt("deptId"),rs.getString("name")));
                                }
           return emp!=null? Optional.of(emp): Optional.empty();
    }

    public ArrayList<Employe> fetchAll( ResultSet rs) throws SQLException{
                            ArrayList<Employe> employes=new ArrayList<>();
                                 while (rs.next()) {
                                      Employe emp=new Employe();
                                      emp.setId(rs.getInt("id"));
                                      emp.setNom(rs.getString("nom_complet"));
                                      emp.setTel(rs.getString("telephone"));
                                      emp.setDepartement(new Departement(rs.getInt("deptId"),rs.getString("name")));
                                      employes.add(emp);
                              }
                           return employes;
                              
}
    @Override
    public ArrayList<Employe> read(int offset, int limit) throws SQLException {
            Connection conn= database.getConnection() ;
            PreparedStatement ps=conn.prepareStatement("SELECT e.id ,e.nom_complet,e.telephone,d.id as deptId,d.name FROM `employe` e INNER JOIN departements d On e.departement_id=d.id ORDER by e.id desc LIMIT ?,?");
            ps.setInt(1, offset);
            ps.setInt(2, limit);
            ResultSet rs=  ps.executeQuery();
            return fetchAll(rs);  
    }
    @Override
    public ArrayList<Employe> read() throws SQLException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'read'");
    }
    @Override
    public int count() throws SQLException {
        Connection conn= database.getConnection() ;
            PreparedStatement ps=conn.prepareStatement("SELECT count(e.id) as count   FROM `employe` e ");
            ResultSet rs=  ps.executeQuery();
            if (rs.next()) {
                 return rs.getInt("count");
            }
            return 0;
    }


    
    
}
