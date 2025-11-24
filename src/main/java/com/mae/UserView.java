package com.mae;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Scanner;

import com.mae.core.factory.EntityName;
import com.mae.core.factory.ServiceFactory;
import com.mae.entity.Departement;
import com.mae.entity.Employe;
import com.mae.services.DepartementService;
import com.mae.services.EmployeService;




public class UserView {
   private static Scanner scanner=new Scanner(System.in);
  
    public static void main(String[] args) throws Exception {
     
        //Couplage Fort
          
           DepartementService ds=(DepartementService)ServiceFactory.getInstance(EntityName.DEPARTEMENT); 
           EmployeService empService=(EmployeService)ServiceFactory.getInstance(EntityName.EMPLOYE);
          //EmployeService es= 
           int offset=0;
           int limit=5;
           int page=1;
             int choix;
            do {
                choix=menu();
              switch (choix) {
                    case 1:
                        System.out.println("Ajouter Departement");
                        Departement departement=saisieDepartement();
                        boolean result=ds.save(departement);
                        if (result) {
                             System.out.println("Departement enregistre avec succes"); 
                        }else{
                            System.out.println("Le Departement existe deja "); 
                        }
                        break;
                    case 2:
                        System.out.println("Afficher tous les departements ");
                        ArrayList<Departement> departements=ds.getAll();
                        afficheDepartements(departements);
                        break;
                    case 3:
                         System.out.println("Ajouter Employe");
                         Employe emp=new Employe();
                         System.out.println("Entrer le telephone");
                         emp.setTel(scanner.next());
                         Optional<Employe> opt= empService.getByTel(emp.getTel());
                         if (opt.isPresent()) {
                             System.out.println("Ce telephone existe deja"); 
                         }else{
                                scanner.nextLine();
                                System.out.println("Entrer le nom ");
                                emp.setNom(scanner.nextLine());
                                departements=ds.getAll();
                                afficheDepartements(departements);
                                System.out.println("Veuillez selectionner un departement");
                                int deptId= scanner.nextInt();
                                  Optional<Departement> depOptional=ds.getById(deptId);
                                  if (depOptional.isPresent()) {
                                       emp.setDepartement(depOptional.get());
                                       empService.save(emp);
                                       System.out.println("Employe enregistre avec succes");

                                  }else{
                                       System.out.println("Veuillez selectionner un bon departement");
                                  }

                              
                         }
                  
                        break;
                    case 4:
                           int pagination=0;
                           int countEmp=empService.countEmploye();

                           int nbrePage=(int)Math.ceil(countEmp/limit);
                           do {
                                 ArrayList<Employe> employes=empService.getAll(offset,limit);
                                 afficheEmployes(employes);
                                 System.out.println("1-Precedent");
                                 System.out.println("2-Suivant");
                                 System.out.println("3-Quitter");
                                
                                pagination= scanner.nextInt();

                              switch (pagination) {
                                case 2:
                                    if (page<=nbrePage) {
                                           page++;
                                          offset=(page-1)*limit; 
                                    }
                                     
                                    break;
                               case 1:
                                    if(page>1){
                                        page--;
                                        offset=(page-1)*limit;
                                    }
                                     
                                    break;
                                default:
                                    break;
                              }
                                 
                                      
                                      /*. 
                                          10 employes /Limit 4. ==> 2 pages de 4 + 1 page de 2   
                                          page=1 0,5 ==>  0,1,2,3,4
                                          page=2 5,5 ==>  5,6,7,8,9
                                          page=3 10,5 ==> 10,11,12,13,14
                                           ofsset =(page-1)*limit 
                                           page=1  offset=(1-1)*5 =0 
                                           page=2  offset=(2-1)*5 =5 
                                           page=3  offset=(3-1)*5 =10 
                                       */
                                
                           } while (pagination!=3);
                            
                        break;

                     case 6:
                        System.out.println("Afficher les employes d'un departement");

                        break;
                    case 5:
                        System.out.println("Quitter");
                        break;
                
                    default:
                        System.out.println("Choix invalide");
                        break;
               } 
                
            }    
                        while (choix!=5);
        
    }

   public static int menu() {
        System.out.println("1- Ajouter Departement");
        System.out.println("2- Afficher tous les departements");
        System.out.println("3- Ajouter Employe");
        System.out.println("4- Afficher les employes d'un departement");
        System.out.println("5- Quitter");
        return scanner.nextInt();
    }

    public static Departement saisieDepartement() {
        System.out.println("Nom du departement : ");
        String nom=scanner.next();
        Departement departement=new Departement();
        departement.setNom(nom);
        return departement;
    }

    public static void afficheDepartements(ArrayList<Departement> departements) {
        for (Departement departement : departements) {
            System.out.println(departement.getId()+"- "+departement.getNom());
        }
    }

     public static void afficheEmployes(ArrayList<Employe> employes) {
        for (Employe emp : employes) {
              System.out.println(emp);
        }
    }



}
