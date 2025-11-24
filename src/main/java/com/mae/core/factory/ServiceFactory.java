package com.mae.core.factory;

import com.mae.repository.DepartementRepository;
import com.mae.repository.EmployeRepository;
import com.mae.services.impl.DepartementServiceImpl;
import com.mae.services.impl.EmployeServiceImpl;

public class ServiceFactory {
    

    public static Object getInstance(EntityName entityName) {
        switch (entityName) {
             case EMPLOYE:
                         EmployeRepository employeRepository=(EmployeRepository) RepositoryFactory.getInstance(EntityName.EMPLOYE);
                        return new EmployeServiceImpl(employeRepository);
              case DEPARTEMENT:
                  DepartementRepository departementRepository=(DepartementRepository) RepositoryFactory.getInstance(EntityName.DEPARTEMENT);
                 return new DepartementServiceImpl(departementRepository);
             default:
                return null;
        }
        
    }
}
