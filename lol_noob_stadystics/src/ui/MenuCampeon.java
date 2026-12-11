/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.util.List;
import lol_noob_stadystics.modelo.Campeon;
import lol_noob_stadystics.persistencia.CampeonDAO;

/**
 *
 * @author Usuario
 */
public class MenuCampeon {
    CampeonDAO campeonDAO = new CampeonDAO();
    
    public void listar(){
        try{
         List<Campeon> lista = campeonDAO.listarTodos(); 
         if(lista.isEmpty()){
             System.out.println("No hay campeones guardados, introduzca uno. ");
             return;
             
         }
         for (Campeon c: lista){
             System.out.println(c.getId() +  " | valor " + c.getValor());   
        }
         
        }catch(Exception e){
            System.out.println("Error al hacer la lista;" + e.getMessage());    
        }
        
    }
    
}
