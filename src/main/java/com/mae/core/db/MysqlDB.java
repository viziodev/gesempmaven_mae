package com.mae.core.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MysqlDB implements Database{
   private final String url="jdbc:mysql://localhost:8889/symf_glrs_2026";
   private  final String user="root";
   private final String password="root";
   private Connection connection=null;

   @Override
   public Connection getConnection() {
      return connection;
   }

   @Override
   public void  openConnexion(){
         try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection=DriverManager.getConnection(url, user, password);
         } catch (ClassNotFoundException e) {
            System.out.println("Probleme de chargenent du driver");
         } catch (SQLException e) {
             System.out.println("Probleme de connexion a la Bd");
         }
   }

   @Override
   public void closeConnexion() {
       try {
         if(connection!=null){
               connection.close();
          }
       } catch (SQLException e) {
           System.out.println("Probleme de Fermeture de la Base donnee");
       }
  
   }
}
