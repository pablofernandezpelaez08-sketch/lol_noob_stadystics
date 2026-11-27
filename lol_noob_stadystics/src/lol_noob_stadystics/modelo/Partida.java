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
public abstract class Partida implements Exportable {

    private int id;

    private Campeon campeon;
    private LocalDate fecha;
    private int duracionMIN;
    private boolean victoria;
    private int kills;
    private int deaths;
    private int assistants;
    //Constructor

    public Partida(Campeon campeon, LocalDate fecha, int duracionMIN, boolean victoria, int kills, int deaths, int assistants) {

        this.setCampeon(campeon);
        this.setFecha(fecha);
        this.setDuracionMIN(duracionMIN);
        this.setVictoria(victoria);
        this.setKills(kills);
        this.setDeaths(deaths);
        this.setAssistants(assistants);
    }
/** Texto común que reutilizan los resumen() de las subclases. */

    protected String textoBasico() {

        return String.format("%s %d/%d/%d | KDA %.2f | %s",

                campeon.getNombre(), kills, deaths, assistants,

                calcularKDA(), victoria ? "Victoria" : "Derrota");

    }
    //Si deaths en partida tiene un valor de 0, se contará con el número 1 al hacer la division, igual que si el cotador de deaths es igual a
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public abstract String getTipo();

    public abstract String resumen();

    public static double calcularKDA(int kills, int deaths, int assistants) {
        if (deaths == 0) {
            deaths = 1;

        }
        int KDA = (kills + assistants) / deaths;
        return KDA;

    }

    public double calcularKDA() {
        return calcularKDA(this.kills, this.deaths, this.assistants);
    }

    public Campeon getCampeon() {
        return campeon;
    }

    public void setCampeon(Campeon campeon) {
        this.campeon = campeon;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public int getDuracionMIN() {
        return duracionMIN;
    }

    public void setDuracionMIN(int duracionMIN) {
        this.duracionMIN = duracionMIN;
    }

    public boolean getVictoria() {
        return victoria;
    }

    public void setVictoria(boolean victoria) {
        this.victoria = victoria;
    }

    public int getKills() {
        return kills;
    }

    public void setKills(int kills) {
        this.kills = kills;
        if (kills < 0){
            throw new IllegalArgumentException("Las kills no pueden ser negativas");
        }
    }

    public int getDeaths() {
        return deaths;
        
    }

    public void setDeaths(int deaths) {
        if(deaths < 0 ){
            throw new IllegalArgumentException("Las muertes no pueden ser negativas");
        }
        this.deaths = deaths;
        
    }

    public int getAssistants() {
        return assistants;
    }

    public void setAssistants(int assistants) {
        if(assistants < 0){
            throw new IllegalArgumentException("Las asistencias no pueden ser negativas");
        }
        this.assistants = assistants;
        
    }

    @Override
    public String toString() {
        return "Partida{" + "id=" + id + " " + resumen() + '}';
    }
    protected String datosComunes(){
        return id + ";" + getTipo() + ";" + campeon.getNombre() + ";" + kills + ";" + deaths + ";" + assistants + ";" + victoria + ";" + fecha;
    }
}
