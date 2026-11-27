/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lol_noob_stadystics.persistencia;
import java.sql.*;
import lol_noob_stadystics.modelo.Campeon;
/**
 *
 * @author Usuario
 */
public class CampeonDAO {
   public void insertar(Campeon c){
     String sql = "INSERT INTO campeon (nombre, rol, valor) VALUES (?, ?, ?)";
     
       try {
        Connection conexion  = ConexionBD.conectar();
        PreparedStatement comandoSQL = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        comandoSQL.setString(1,c.getNombre());
        comandoSQL.setString(2, c.getRol());
        comandoSQL.setInt(3, c.getValor());
        comandoSQL.execute();
        ResultSet claveGenerada = comandoSQL.getGeneratedKeys(); 
        if(claveGenerada.next()){
            c.setId(claveGenerada.getInt(1));
            System.out.println("Campeon Guardado correctamente");
                     } else{
            System.out.println("Campeon no guardado correctamente");
        }
        
       } catch (SQLException e) {
           System.out.println("No se ha podido establecer conexion: " + e.getMessage());
       }
   }
    

}
