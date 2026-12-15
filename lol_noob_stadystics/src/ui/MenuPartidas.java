package ui;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;
import lol_noob_stadystics.modelo.Campeon;
import lol_noob_stadystics.modelo.Partida;
import lol_noob_stadystics.modelo.PartidaClasificatoria;
import lol_noob_stadystics.modelo.PartidaNormal;
import lol_noob_stadystics.persistencia.CampeonDAO;
import lol_noob_stadystics.persistencia.PartidaDAO;




/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Usuario
 */
//-----------Menu Principal-------------//
public class MenuPartidas {

    public MenuPartidas(Scanner sc) {
    }
     private final PartidaDAO partidaDAO = new PartidaDAO();
    private final CampeonDAO campeonDAO = new CampeonDAO();
    private final Scanner teclado = new Scanner(System.in);
   public void mostrar(){
       int opcion;
       do{
           System.out.println("==== MENU PARTIDAS ===");
           System.out.println("1. Listar partidas");
           System.out.println("2. Añadir partida");
           System.out.println("3. Buscar partida por id");
           System.out.println("4. Buscar Partidas por Campeon");
           System.out.println("5. Buscar partida por KDA");
           System.out.println("6. dificar Partida");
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
                  buscarPorID();
                  break;
              case 4:
                  buscarPorCampeon();
                  break;
              case 5:
                  buscarPorKDA();
                  break;
              case 6:
                  modificar();
                  break;
                 case 0:
                   break;
              default:
                  System.out.println("Opcion no valida");
                  
              
          }
        }while (opcion != 0);
           
       }
   //------------OPCIONES-------------//
  
   public void listar(){
       try{
           List<Partida> lista = partidaDAO.listarTodos();
           mostrarLista(lista, "No hay partidas guardadas, intrduzca una partida");
           
          
                   
       }catch(Exception e){
           
           System.out.println("No se ha podido establecer conexion" + e.getMessage());
           e.printStackTrace();
       }
           
   }
public void añadir(){
    try{
        //7Elegir campeon existente 
        List<Campeon> campeones = campeonDAO.listarTodos();
        if (campeones.isEmpty()){
            System.out.println("No hay campeones, añada uno antes en e menu de campeones");
            return;
        }
        for (Campeon c : campeones){
            System.out.println(c.getId() + "|" + c.getNombre());
        }
        int idCampeon = leerEntero("Id del campeon: ");
        Campeon campeon = campeonDAO.buscarID(idCampeon);
        if(campeon == null){
            System.out.println("No existe ningun campeon con id " + idCampeon);
            return;
        }
        LocalDate fecha = leerFecha("Fecha(aaaa-mm-dd): ");
        int duracion = leerEntero("Duracion en minutos: ");
        boolean victoria = leerSiNo("Victoria? (s/n): ");
        int kills = leerEntero( "Kills: ");
        int deaths = leerEntero("Deaths: ");
        int assists = leerEntero("Assists: ");
        System.out.println("Tipo de partida: 1. Clasificatoria 2. Normal");
        int tipo = leerEntero("Elige tipo:");
        Partida p;
        if(tipo ==1){
            System.out.println("Cola(por ejemplo SOLOQ):");
            String cola = teclado.nextLine().trim();
            int lp = leerEntero("Cambio de LP(puede ser negativo): ");
            p = new
                PartidaClasificatoria(cola, lp, campeon, fecha, duracion, victoria, kills, deaths, assists);

        } else if ( tipo == 2) {

                System.out.println("Modo (por ejemplo BLIND):");
                String modo = teclado.nextLine().trim();
                p = new PartidaNormal ( modo, campeon, fecha , duracion, victoria, kills, deaths, assists);
                } else{
            System.out.println("Tipo no valido");
            return;
        }
        partidaDAO.insertarPartida(p);
        System.out.println("Partida Guardada correctamente con id" + p.getId()) ;
      } catch (Exception e){
          System.out.println("Error al añadir la partida: " + e.getMessage());
          e.printStackTrace();
      }
    
}
public void buscarPorID(){
    try{
      int id = leerEntero("ID de la partida: ");
        Object p = null;
      if (p != null){
          System.out.println(p);
      }else{
          System.out.println("No existe ninguna partida con id" + id);
          
      }
    }catch(Exception e){
        System.out.println("Error al buscar" + e.getMessage());
        e.printStackTrace();
}

}
public void buscarPorCampeon(){
    try{
        System.out.println("Nombre del campeon: ");
        String nombre = teclado.nextLine().trim();
        List<Partida> lista = partidaDAO.buscar(nombre);
        mostrarLista(lista, "no hay partidas de " + nombre + ".");
        
        
    }catch(Exception e){
        System.out.println("Error al buscar" + e.getMessage());
        e.printStackTrace();
    }
}
public void buscarPorKDA(){
  try{
   double min = leerDecimal("KDA minimo")  ;
   double max = leerDecimal ("KDA maximo");
   List<Partida> lista = partidaDAO.buscar(min, max);
   mostrarLista(lista, "no ha partidas en ese rango de KDA");
   
  }catch(Exception e){
      System.out.println("Error a busccar" + e.getMessage());
      
  }
}
   public void modificar(){
       try{
           int id = leerEntero("Id de la partida a modificar");
           Partida actual = partidaDAO.buscar(id);
           if(actual == null){
               System.out.println("No existe ninguna partida con id " + id);
               return;
               
           }
           System.out.println("Partida actual: " + actual);
           System.out.println("Introduce los nuevos valores");
           int duracion = leerEntero("Duracion en minutos:");
           boolean victoria = leerSiNo("Victoria? (s/n): ");
           int kills = leerEntero("Kills: ");
           int deaths = leerEntero("Deaths: ");
           int assists = leerEntero("Assists: ");
           //Se crea un objeto del mismo tipo conservando campeon, fecha, cola, lp y modo
           Partida nueva = null;
           if( actual instanceof PartidaClasificatoria ){
               PartidaClasificatoria pc = (PartidaClasificatoria) actual;
               
           PartidaClasificatoria(pc.getCola(), pc.getLpCambio(), actual.getCampeon(),actual.getFecha(), actual.getDuracionMIN(),actual.getKills(), actual.getDeaths(), actual.getAssists() )
         ;
           
           }else{
               PartidaNormal pn = (PartidaNormal) actual;
               PartidaNormal(pn.getModo(), actual.getCampeon(), actual.getFecha(), actual.getDuracionMIN(), actual.getVictoria(), actual.getVictoria(), actual.getKills(), actual.getDeaths(), actual.getAssists());
          
           }
           nueva.setId(actual.getId());
           if (partidaDAO.actualizar(nueva)){
               System.out.println("Partida actualizada");
           }else{ 
               System.out.println("Partida Actualizada");
           }
           
           
       }catch(Exception e){
           System.out.println("Error al modificar: " + e.getMessage());
           e.printStackTrace();
           
       }
   }
       

    

   
    // ----------------AUXILIARES------------------- //
    private void  mostrarLista(List<Partida>lista, String mensajeVacio){
        if(lista.isEmpty()){
            System.out.println(mensajeVacio);
            return;
            
        }
        for (Partida p : lista){
            System.out.println(p);
            
        }
    }
    private int leerEntero(String mensaje){
        while (true){
            System.out.println(mensaje);
            String texto = teclado.nextLine().trim();
            try{
                return Integer.parseInt(texto);
            }catch(Exception e){
                System.out.println("Escribe un numero entero");
                
            }
            
            
        }
    }
private double leerDecimal(String mensaje){
while (true){
    System.out.println(mensaje);
    String texto = teclado.nextLine().trim().replace(',', '.');
    try{
        return Double.parseDouble(texto);
        
    }catch(NumberFormatException e){
        System.out.println("Escribe un numero, no otra cosa");
        
        
        
    }
            
} 
 
}
private boolean leerSiNo(String mensaje){
    while(true){
        System.out.println(mensaje);
        String texto = teclado.nextLine().trim().toLowerCase();
        if (texto.equals("s")){
            return true;
        }
        if (texto.equals("n")){
            return false;
        }
        System.out.println("Escrie s o n");
    }
}
private LocalDate leerFecha(String mensaje){
    while (true){
        System.out.println(mensaje);
        String texto = teclado.nextLine().trim();
        try{
          return LocalDate.parse(texto);
        }catch(DateTimeParseException e){
            System.out.println("Formato no valido. Usa aaaa-mm-dd, por ejemplo 2026-11-27");
            
            
        }
    }
    
}

    private void mostrarLista(List<Partida> partidas) {

if (partidas.isEmpty()) {

System.out.println("No se ha encontrado ninguna partida");

return;

}

for (Partida p : partidas) {

System.out.println(p);

}

}

    private void PartidaClasificatoria(String cola, int lpCambio, Campeon campeon, LocalDate fecha, int kills, int deaths, int assists, int assists1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void PartidaNormal(String modo, Campeon campeon, LocalDate fecha, int duracionMIN, boolean victoria, boolean victoria1, int kills, int deaths, int assists) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}      
   





    