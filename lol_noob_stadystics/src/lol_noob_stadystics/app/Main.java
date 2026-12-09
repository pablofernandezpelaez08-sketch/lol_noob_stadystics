/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lol_noob_stadystics.app;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;
import lol_noob_stadystics.modelo.Campeon;
import lol_noob_stadystics.modelo.Partida;
import lol_noob_stadystics.modelo.PartidaClasificatoria;
import lol_noob_stadystics.modelo.PartidaNormal;
import lol_noob_stadystics.persistencia.CampeonDAO;
import lol_noob_stadystics.persistencia.ConexionBD;
import lol_noob_stadystics.persistencia.PartidaDAO;

/**
 *
 * @author Usuario
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        /*     try {
            ConexionBD.conectar();
            System.out.println("Te has conectado correctamente a la base de datos");
        } catch (Exception e) {
            System.out.println("La conexion no se ha podido realizar" + e.getMessage());
        }
        Campeon campeon = new Campeon("Pedro Sanchez", "corruptor exorcista", 33);
        Campeon campeon2 = new Campeon("Isabel Ayuso", "Corruptora politica", 45);

        Partida partida1 = new PartidaClasificatoria(PartidaClasificatoria.SOLOQ, 25, campeon, LocalDate.of(1950, 1, 20), 30, true, 12, 2, 9);
        Partida partida2 = new PartidaClasificatoria(PartidaClasificatoria.FLEX, 56, campeon2, LocalDate.of(2026, 11, 28), 26, true, 18, 0, 9);
        Partida partida3 = new PartidaNormal(PartidaNormal.MODO_BLIND, campeon2, LocalDate.of(2026, 11, 27), 65, false, 1, 0, 2);
        List<Partida> partidas = new ArrayList<>();
        partidas.add(partida1);
        partidas.add(partida2);
        partidas.add(partida3);

        for (Partida p : partidas) {
            System.out.println(p.resumen());
            System.out.println(p.toLineaExportar());

           
        }
        System.out.println("KDA partida 1: " + partida1.calcularKDA());
        System.out.println("KDA partida 2:" + partida2.calcularKDA());
try {
  Partida partida33 = new PartidaClasificatoria(PartidaClasificatoria.SOLOQ, 25, campeon, LocalDate.of(1950, 1, 20), 30, true, 12, 2, 9);  
    System.out.println("acaba de aceptar valores negativos");
}catch (Exception e){
    System.out.println("Errorrrrrrrrrrr rorororororororor" + e.getMessage());
    
}
    }
         */

        // prueba insercion campeon
        /*
 Campeon c = new Campeon("Garen", "Luchador", 52 );
        System.out.println("Antes de insertir, su id es: " + c.getId());
 CampeonDAO dao = new CampeonDAO();
        try {
            dao.insertar(c);
            System.out.println("Su id despues de insertar es " + c.getId() );
            
        } catch (Exception e) {
            System.out.println("No se ha podido establecer conexion correctamente" + e.getMessage());
        }
         */
        CampeonDAO campeonDAO = new CampeonDAO();
        PartidaDAO partidaDAO = new PartidaDAO();
        try {
            Campeon viego = new Campeon("Viego ", " Asesino ", 1);
            Partida partidaRanked= new PartidaClasificatoria(PartidaClasificatoria.SOLOQ, 52, viego, LocalDate.of(2020, 3, 20), 65, true, 12, 5, 9);
            //Partida partidaClassic = new PartidaNormal(PartidaNormal.MODO_BLIND, viego, LocalDate.of(2026, 11, 27), 65, false, 1, 0, 2);
            partidaDAO.insertarPartida(partidaRanked);
            int id = partidaRanked.getId();
            System.out.println("antes de actualizar " + partidaDAO.buscar(id).resumen());
            
            partidaRanked.setDeaths(45);
            partidaRanked.setAssists(19);
            partidaRanked.setKills(2);
            boolean ok = partidaDAO.actualizar(partidaRanked);
            System.out.println("actualizado? " + ok);
            System.out.println("despues de actualizar " + partidaDAO.buscar(id).resumen());
        } catch (Exception e){
            System.out.println("La tostadora se ha quemado"+ e.getMessage());
            
            
            
        
          
            
        }
        
    }
    

}
