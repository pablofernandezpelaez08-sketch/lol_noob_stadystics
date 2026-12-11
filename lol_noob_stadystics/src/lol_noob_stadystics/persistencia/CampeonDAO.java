/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lol_noob_stadystics.persistencia;

import com.mysql.cj.protocol.Resultset;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import lol_noob_stadystics.modelo.Campeon;

/**
 *
 * @author Usuario
 */
public class CampeonDAO {

    public void insertar(Campeon c) {
        String sql = "INSERT INTO campeon (nombre, rol, valor) VALUES (?, ?, ?)";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement comandoSQL = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            comandoSQL.setString(1, c.getNombre());
            comandoSQL.setString(2, c.getRol());
            comandoSQL.setInt(3, c.getValor());
            comandoSQL.execute();
            ResultSet claveGenerada = comandoSQL.getGeneratedKeys();
            if (claveGenerada.next()) {
                c.setId(claveGenerada.getInt(1));
                System.out.println("Campeon Guardado correctamente");
            } else {
                System.out.println("Campeon no guardado correctamente");
            }

        } catch (SQLException e) {
            System.out.println("No se ha podido establecer conexion: " + e.getMessage());
        }

    }

    public List<Campeon> listarTodos() {
        List<Campeon> campeones = new ArrayList<>();
        String cadenaSQL = "SELECT * FROM campeon";
        try {
            Connection conexion = ConexionBD.conectar();
            Statement st = conexion.createStatement(
                    ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY
            );
            ResultSet resultado = st.executeQuery(cadenaSQL);
            resultado.beforeFirst();
            System.out.println("campeon encontrado");
            while (resultado.next()) {
                int id = resultado.getInt("id");
                String nombre = resultado.getString("nombre");
                String rol = resultado.getString("rol");
                int valor = resultado.getInt("valor");
                Campeon c = new Campeon(nombre, rol, valor);
                c.setId(id);
                campeones.add(c);
            }

        } catch (Exception e) {
            System.out.println("Feijooo ha ganado las elecciones viva el rey y viva españa" + e.getMessage());

        }

        return campeones;
    }
    public Campeon buscarID(int id){
       String cadenaSQL = "SELECT * FROM campeon WHERE id = ?";
       try {
           Connection conexion = ConexionBD.conectar();
          PreparedStatement comandoSQL = conexion.prepareStatement(cadenaSQL);
          comandoSQL.setInt(1, id);
           ResultSet resultado = comandoSQL.executeQuery();
           System.out.println("informacion de campeon detectada ");
           if(resultado.next()){
                String nombre = resultado.getString("nombre");
                String rol = resultado.getString("rol");
                int valor = resultado.getInt("valor"); 
                Campeon c = new Campeon (nombre, rol, valor);
                c.setId(id);
                return c;
           }
           
       } catch(Exception e){
           System.out.println("Ha habido un error en el sistema" + e.getMessage());
           
           
           
           
       }
        return null;
    }
public boolean eliminar(int id){
    String cadenaSQL = "DELETE FROM campeon WHERE id = ?";
    boolean eliminado = false;
    try {
         Connection conexionBD = ConexionBD.conectar();
            PreparedStatement comandoSQL = conexionBD.prepareStatement(cadenaSQL);
            comandoSQL.setInt(1,id);
            eliminado = comandoSQL.executeUpdate() > 0;
            






    } catch (Exception e) {
        System.out.println("Se ha quemado la base de datos" + e.getMessage());
    }
    return eliminado;
}
}
