/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lol_noob_stadystics.modelo;
//Isabel Ayuso = I love fruta
/**
 *
 * @author Usuario
 */
public class Campeon { 
    
 private int id;
 private String nombre;
 private String rol;
 private int valor;
 
 public Campeon(String nombre, String rol, int valor){
     this.setNombre(nombre);
     this.setRol(rol);
     this.setValor(valor) ;       
 }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre del campeón no puede estar vacio");
           
        }
        this.nombre = nombre;
        
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        if (rol == null){
            rol = "";
        }
        this.rol = rol;
    }

    public int getValor() {
        
        return valor;
        
    }

    public void setValor(int valor) {
        if ( valor == 0  ){
            throw new IllegalArgumentException("El valor no puede estar vacío");
            
        }
        
            
        
        this.valor = valor;
    }
 
 public String toString(){
   
     return nombre + " " + rol + " " + valor ;  
 }
 

    

  
  
          
  
             
}
