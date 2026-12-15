/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.awt.BorderLayout;
import java.time.Clock;
import java.util.List;
import java.util.Scanner;
import lol_noob_stadystics.modelo.Campeon;
import lol_noob_stadystics.persistencia.CampeonDAO;

/**
 *
 * @author Usuario
 */
public class MenuCampeon {

    public MenuCampeon(Scanner sc) {
    }
    private final CampeonDAO campeonDAO = new CampeonDAO();
private final Scanner teclado = new Scanner(System.in);


  // ------------------Menu principal---------------------//
public void mostrar(){
int opcion;
do {
    System.out.println("=== MENU CAMPEONES ===");
        System.out.println("1. Listar campeones");
        System.out.println("2. Añadir campeon");
        System.out.println("3. Buscar campeon por id");
        System.out.println("0. volver");
       opcion = leerEntero("Elige una opcion");
switch (opcion){
    case 1:
        listar();
        break;
            case 2:
                
                añadir();
                break;
                    case 3:
                        break;
                            case 0:
                                System.out.println("Saliendo del menu campeones");
                                break;
                            default:
                                    System.out.println("Opcion no valida");
                                    
}
    
                                
                          
} while (opcion !=0);

}
//-----------Opciones-------------//
public void listar(){
    try{
       List<Campeon> lista = campeonDAO.listarTodos();
       if (lista.isEmpty()){
        System.out.println("No hay campeones guardados, introduzca uno");
        return;
       }
        for(Campeon c: lista){
            System.out.println(c.getId() + "|" + c.getNombre() + "|" + c.getRol() + "| valor" + c.getValor());
} }catch(Exception e){
        System.out.println("No se ha podido establecer conexion con la base de datos" + e.getMessage());
e.getStackTrace();
     }
  }
public void añadir(){
    try{
        System.out.println("Nombre: ");
        String nombre = teclado.nextLine().trim();
        System.out.println("Rol: ");
        String rol = teclado.nextLine().trim();
        int valor = leerEntero("Valor: ");
        if(nombre.isEmpty()||rol.isEmpty()){
            System.out.println("El nombre y el rol no pueden estar vacios. ");
            return;
      }
     Campeon c = new Campeon(nombre, rol, valor);
     campeonDAO.insertar(c);
        System.out.println("Campeon Guardado con id " + c.getId());

        
        
        
                
                
        
    }catch(Exception e){
        System.out.println("No se ha podido establecer conexion con la base de datos" + e.getMessage());
        
    }
}
 public void buscarPorId(){
     try{
         int id = leerEntero("Id del campeon: ");
         Campeon c = campeonDAO.buscarID(id);
         if(c != null){
             System.out.println("|" + c.getNombre() + "|" + c.getRol() +"| valor" + c.getValor());
         }else{
             System.out.println("No existe ningun campeon con id" + id);
         }
     }catch(Exception e){
         System.out.println("No se ha podido establecer conexion con la base de datos" + e.getMessage());
     e.printStackTrace();
     }  
 } 
 //---------------------Auxiliar-----------------------//
 
 private int leerEntero(String mensaje) {
     while(true){
         System.out.println(mensaje);
         String texto = teclado.nextLine().trim();
         try{
           return Integer.parseInt(texto);
          }catch(NumberFormatException e){
             System.out.println("Escbribe un numero entero.");
         }
                 
     }
     
      
    }
 
    

    

}



    
    
    

