/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.util.List;
import java.util.Scanner;
import lol_noob_stadystics.modelo.Campeon;

/**
 *
 * @author Usuario
 */
public class MenuPrincipal {
   Scanner scanner = new Scanner(System.in);
   public void iniciar(){
       int opcion = -1;
       do{
           System.out.println("---Bienvenido a LoL noob stadistics---");  
           System.out.println("Estan son las acciones, elige una");
           System.out.println("Introduce 1 para acceder a Campeones");
           System.out.println("Introduce 2 para acceder a Partidas");
           System.out.println("Introduce 3 para acceder a Estadísticas");
           System.out.println("Si necesita salir en cualquier momento, introduce 0");
           System.out.println("Intoduzca su opción: ");
           try{
            opcion = Integer.parseInt(scanner.nextLine());
            switch(opcion){
                case 1:
                    System.out.println("Campeones");
                    break;
                case 2:
                    System.out.println("Partidas");
                    break; 
                case 3:
                    System.out.println("Estadísticas");
                    break;
                case 0:
                    System.out.println("regreso");
                    break;
                default: 
                    System.out.println("Introduce una opcion correcta");
                    break;
            
                            
                
            }
           }catch(Exception e){
               System.out.println("Ha habido un problema " + e.getMessage());
           }
           
                   
       }while(opcion != 0);
    
   }
}
