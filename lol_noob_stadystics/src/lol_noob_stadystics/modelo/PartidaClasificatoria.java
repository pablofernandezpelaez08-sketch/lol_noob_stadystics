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
public class PartidaClasificatoria extends Partida {

    public static final String TIPO = "CLASIFICATORIA";
    public static final String SOLOQ = "SOLOQ";
    public static final String FLEX = "FLEX";
    private String cola; 
    private int lpCambio;

    public PartidaClasificatoria(String cola, int lpCambio, Campeon campeon, LocalDate fecha, int duracionMIN, boolean victoria, int kills, int deaths, int assistants) {
        super(campeon, fecha, duracionMIN, victoria, kills, deaths, assistants);
        this.setCola(cola);
        this.lpCambio = lpCambio;
    }

    @Override
    public String getTipo() {
    
        return TIPO;
    }

    @Override

    public String resumen() {

        return "[" + TIPO + " " + cola + "] " + textoBasico()

                + String.format(" | %+d LP", lpCambio);

    }

    @Override
    public String toLineaExportar() {
       return datosComunes() + ";" + cola + ";" + lpCambio + ";";
    }

    public String getCola() {
        return cola;
    }

    public void setCola(String cola) {
        if(!SOLOQ.equals(cola)&& !FLEX.equals(cola)){ 
            throw new IllegalArgumentException("La cola solo puede ser SoloQ o Flex");
            
            
            
        }
        this.cola = cola;
    }

    public int getLpCambio() {
        return lpCambio;
    }

    public void setLpCambio(int lpCambio) {
        this.lpCambio = lpCambio;
    }

}
