/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lol_noob_stadystics.app;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lol_noob_stadystics.modelo.Campeon;
import lol_noob_stadystics.modelo.Partida;
import lol_noob_stadystics.modelo.PartidaClasificatoria;
import lol_noob_stadystics.modelo.PartidaNormal;
import lol_noob_stadystics.persistencia.CampeonDAO;
import lol_noob_stadystics.persistencia.ConexionBD;
import lol_noob_stadystics.persistencia.PartidaDAO;
import ui.MenuPrincipal;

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
      // CampeonDAO campeonDAO = new CampeonDAO();
        //PartidaDAO partidaDAO = new PartidaDAO();
        /*try {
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
            
            
            
            
        
          
            
        }*/
       // Ajusta los imports/paquete a los de tu proyecto (modelo, persistencia...)
// import modelo.*;
// import persistencia.*;


      /*  CampeonDAO campeonDAO = new CampeonDAO();
        PartidaDAO partidaDAO = new PartidaDAO();

        try {
            // ---------- 1. ARRANQUE: cargar la BD en memoria ----------
            // List -> orden y recorrido de partidas. Map -> acceso rapido al campeon por nombre.
            List<Partida> partidas = partidaDAO.listarTodos();
            Map<String, Campeon> campeones = new HashMap<>();
            for (Campeon c : campeonDAO.listarTodos()) {
                campeones.put(clave(c.getNombre()), c);
            }
            System.out.println("== ARRANQUE ==");
            System.out.println("Partidas en BD: " + partidas.size()
                    + " | Campeones en BD: " + campeones.size());
            for (Partida p : partidas) {
                System.out.println("  " + p.resumen());
            }

            // ---------- 2. GUARDAR 3 PARTIDAS (ambos tipos) ----------
            System.out.println("\n== GUARDAR ==");
            // Sin espacios sobrantes en nombre/rol, o buscar("viego") no encontrara nada.
            Campeon viego = obtenerCampeon(campeones, "Viego", "Asesino", 1);
            Campeon ahri = obtenerCampeon(campeones, "Ahri", "Mago", 2);

            Partida ranked1 = new PartidaClasificatoria(PartidaClasificatoria.SOLOQ, 52, viego,
                    LocalDate.of(2026, 3, 20), 65, true, 12, 5, 9);
            Partida normal1 = new PartidaNormal(PartidaNormal.MODO_BLIND, viego,
                    LocalDate.of(2026, 11, 27), 30, false, 1, 3, 2);
            Partida ranked2 = new PartidaClasificatoria(PartidaClasificatoria.SOLOQ, -18, ahri,
                    LocalDate.of(2026, 12, 1), 38, false, 4, 7, 6);

            System.out.println("id campeon antes (ahri): " + ahri.getId());
            for (Partida p : new Partida[]{ranked1, normal1, ranked2}) {
                System.out.println("id antes de insertar: " + p.getId());
                partidaDAO.insertarPartida(p);
                System.out.println("id despues de insertar: " + p.getId());
                partidas.add(p); // mantener la List en memoria sincronizada con la BD
            }

            // ---------- 3. LISTAR (polimorfismo, sin instanceof) ----------
            System.out.println("\n== LISTAR ==");
            for (Partida p : partidaDAO.listarTodos()) {
                System.out.println("  " + p.resumen());
            }

            // ---------- 4. BUSCAR por las tres vias ----------
            System.out.println("\n== BUSCAR ==");
            int id = ranked1.getId();
            Partida porId = partidaDAO.buscar(id);
            System.out.println("buscar(id=" + id + "): " + (porId != null ? porId.resumen() : "null"));

            Partida inexistente = partidaDAO.buscar(-1);
            System.out.println("buscar(id=-1): " + (inexistente == null ? "null (correcto)" : inexistente.resumen()));

            System.out.println("buscar(\"viego\"):");
            for (Partida p : partidaDAO.buscar("viego")) {
                System.out.println("  " + p.resumen());
            }
            System.out.println("buscar(\"VIEGO\") (debe dar lo mismo): "
                    + partidaDAO.buscar("VIEGO").size() + " resultados");

            System.out.println("buscar(kda 1.0 - 5.0):");
            for (Partida p : partidaDAO.buscar(1.0, 5.0)) {
                System.out.println("  " + p.resumen());
            }

            // ---------- 5. MODIFICAR una ----------
            System.out.println("\n== MODIFICAR ==");
            System.out.println("antes:   " + partidaDAO.buscar(id).resumen());
            ranked1.setKills(2);
            ranked1.setDeaths(45);
            ranked1.setAssists(19);
            boolean actualizada = partidaDAO.actualizar(ranked1);
            System.out.println("actualizada? " + actualizada);
            System.out.println("despues: " + partidaDAO.buscar(id).resumen());

            // ---------- 6. BORRAR otra ----------
            System.out.println("\n== BORRAR ==");
            boolean borrada = partidaDAO.eliminar(ranked2.getId());
            System.out.println("eliminar(id=" + ranked2.getId() + "): " + borrada);
            System.out.println("eliminar(id=-1): " + partidaDAO.eliminar(-1) + " (debe ser false)");
            partidas.remove(ranked2);

            // ---------- 7. ESTADO FINAL ----------
            System.out.println("\n== ESTADO FINAL EN BD ==");
            for (Partida p : partidaDAO.listarTodos()) {
                System.out.println("  " + p.resumen());
            }
            System.out.println("\nEjecuta el programa otra vez: las partidas del arranque deben seguir ahi.");

        } catch (Exception e) {
            System.out.println("La tostadora se ha quemado: " + e.getMessage());
            e.printStackTrace();
        }
    }/*

    /* Clave normalizada para el Map: sin espacios y sin mayusculas. */
   /* private static String clave(String nombre) {
       /* return nombre.trim().toLowerCase();
    }

    /**
     * Reutiliza el campeon si ya existe en el Map (cargado de la BD);
     * si no, lo crea con id 0. PartidaDAO lo guardara antes de la partida.
     */
    /*private static Campeon obtenerCampeon(Map<String, Campeon> campeones,
                                          String nombre, String rol, int valor) {
        Campeon c = campeones.get(clave(nombre));
        if (c == null) {
            c = new Campeon(nombre, rol, valor);
            campeones.put(clave(nombre), c);
        }
        return c;*/
    MenuPrincipal menu = new MenuPrincipal();

menu.iniciar();

    
    }
} 
    
    


