/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lol_noob_stadystics.modelo;

import java.time.LocalDate;

/**
 *
 * @author Usuario
 */
public class PartidaNormal extends Partida {
  public static final String TIPO = "NORMAL";
  public static final String MODO_DRAFT = "DRAFT";
  public static final String MODO_BLIND = "BLIND";
    private String modo;

    public PartidaNormal(String modo, Campeon campeon, LocalDate fecha, int duracionMIN, boolean victoria, int kills, int deaths, int assistants) {
        super(campeon, fecha, duracionMIN, victoria, kills, deaths, assistants);
        this.modo = modo;
        
    }

    public String getModo() {
        return modo;
    }

    public void setModo(String modo) {
        this.modo = modo;
    }
    

    @Override
    public String getTipo() {
      
   return TIPO;
    }

    @Override
    public String resumen() {
        
    return "[" + TIPO + " " + modo + textoBasico() + "]" ; 
    }

    @Override
    public String toLineaExportar() {
     return datosComunes()  + ";;;" + modo; 
    
    }

}
