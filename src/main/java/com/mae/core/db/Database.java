package com.mae.core.db;

import java.sql.Connection;

public interface Database {
   public void  openConnexion();
   public void  closeConnexion();
   public Connection getConnection();
}
