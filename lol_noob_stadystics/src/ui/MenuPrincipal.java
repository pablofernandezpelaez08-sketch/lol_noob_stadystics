/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.sql.SQLException;






import java.util.List;
import java.util.Scanner;
import lol_noob_stadystics.modelo.Campeon;
import lol_noob_stadystics.modelo.Partida;
import lol_noob_stadystics.persistencia.PartidaDAO;

/**
 *
 * @author Usuario
 */
public class MenuPrincipal {
   /*Scanner scanner = new Scanner(System.in);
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
    
   }*/
    private final Scanner sc = new Scanner(System.in);

private final MenuCampeon menuCampeones = new MenuCampeon(sc);

private final MenuPartidas menuPartidas = new MenuPartidas(sc);

private final PartidaDAO partidaDAO = new PartidaDAO();

 

public void iniciar() {

int opcion = -1;

do {

System.out.println();

System.out.println("=== DIARIO LOL ===");

System.out.println("1. Campeones");

System.out.println("2. Partidas");

System.out.println("3. Estadísticas");

System.out.println("0. Salir");

System.out.print("Elige una opción: ");

try {

opcion = Integer.parseInt(sc.nextLine());

switch (opcion) {

case 1:

menuCampeones.mostrar();

break;

case 2:

menuPartidas.mostrar();

break;

case 3:

estadisticas();

break;

case 0:

System.out.println("GG, hasta la próxima");

break;

default:

System.out.println("Opción no válida");

}

} catch (NumberFormatException e) {

System.out.println("Escribe un número");

opcion = -1;

}

} while (opcion != 0);

}

private void estadisticas() {

try {

List<Partida> partidas = partidaDAO.listarTodos();

if (partidas.isEmpty()) {

System.out.println("Todavía no hay partidas guardadas");

return;

}

int victorias = 0;

double sumaKda = 0;

Partida mejor = partidas.get(0);

for (Partida p : partidas) {

if (p.getVictoria()) {

victorias++;

}

sumaKda += p.calcularKDA();

if (p.calcularKDA() > mejor.calcularKDA()) {

mejor = p;

}

}

System.out.println("Partidas jugadas: " + partidas.size());

System.out.println("Victorias: " + victorias + " ("

+ String.format("%.1f", victorias * 100.0 / partidas.size()) + " %)");

System.out.println("KDA medio: " + String.format("%.2f", sumaKda / partidas.size()));

System.out.println("Mejor partida: " + mejor.getCampeon().getNombre()

+ " el " + mejor.getFecha()

+ " con KDA " + String.format("%.2f", mejor.calcularKDA()));

} catch (Exception e) {

System.out.println("Error de base de datos: " + e.getMessage());

}

}

}

