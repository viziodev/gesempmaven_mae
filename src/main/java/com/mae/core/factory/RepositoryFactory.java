package com.mae.core.factory;

import com.mae.core.db.Database;
import com.mae.core.db.DatabaseName;
import com.mae.core.db.MysqlDB;

public class RepositoryFactory {
    private static Persistence persistence=Persistence.DATABASE;
    private static DatabaseName dbName=DatabaseName.MYSQL;
    public static Object getInstance(EntityName entityName) {
        switch (persistence) {
            case MEMORY:
              return  getInstanceMemory(entityName);
            case DATABASE:
            return  getInstanceDatabase(entityName);
            default:
                return null;
        }
    }

    private static Object  getInstanceMemory(EntityName entityName){
        switch (entityName) {
            case DEPARTEMENT:
                return new com.mae.repository.memory.DepartementRepositoryImpl();
            case EMPLOYE:
               return new  com.mae.repository.memory.EmployeRepositoryImpl();
            default:
                return null;
        }
    }

     private static Object  getInstanceDatabase(EntityName entityName){
        switch (entityName) {
            case DEPARTEMENT:
                return new  com.mae.repository.bd.DepartementRepositoryImpl(getDatatbase());
            case EMPLOYE:
               return new  com.mae.repository.bd.EmployeRepositoryImpl(getDatatbase());
            default:
                return null;
        }
    }
    public static Database getDatatbase(){
       switch (dbName) {
        case MYSQL:
               return new MysqlDB();

        default:
            throw new RuntimeException("La base donnee n'est pas defini");
       }
    }
    
}
