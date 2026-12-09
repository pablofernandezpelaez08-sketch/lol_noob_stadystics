/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lol_noob_stadystics.persistencia;

import com.mysql.cj.protocol.Resultset;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lol_noob_stadystics.modelo.Campeon;
import lol_noob_stadystics.modelo.Partida;
import lol_noob_stadystics.modelo.PartidaClasificatoria;
import lol_noob_stadystics.modelo.PartidaNormal;

/**
 *
 * @author Usuario
 */
public class PartidaDAO {

    private final CampeonDAO campeonDAO = new CampeonDAO();

    public void insertarPartida(Partida p) {
        if (p.getCampeon().getId() == 0) {
            campeonDAO.insertar(p.getCampeon());
        }
        String sql = "INSERT INTO partida "
                + "(campeon_id, fecha, duracion_min, victoria, kills, deaths, assists, tipo, cola, lp_cambio, modo) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement comandoSQL = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            comandoSQL.setInt(1, p.getCampeon().getId());
            comandoSQL.setDate(2, Date.valueOf(p.getFecha()));
            comandoSQL.setInt(3, p.getDuracionMIN());
            comandoSQL.setBoolean(4, p.getVictoria());
            comandoSQL.setInt(5, p.getKills());
            comandoSQL.setInt(6, p.getDeaths());
            comandoSQL.setInt(7, p.getAssists());
            comandoSQL.setString(8, p.getTipo());
            if (p instanceof PartidaClasificatoria) {
                PartidaClasificatoria pc = (PartidaClasificatoria) p;
                comandoSQL.setString(9, pc.getCola());
                comandoSQL.setInt(10, pc.getLpCambio());
                comandoSQL.setNull(11, Types.VARCHAR);
            } else {
                PartidaNormal pn = (PartidaNormal) p;
                comandoSQL.setNull(9, Types.VARCHAR);
                comandoSQL.setNull(10, Types.INTEGER);
                comandoSQL.setString(11, pn.getModo());

            }
            comandoSQL.execute();
            ResultSet rs = comandoSQL.getGeneratedKeys();
            if (rs.next()) {
                p.setId(rs.getInt(1));
            }

        } catch (Exception e) {
            System.out.println("No se ha podido establecer conexion con la base" + e.getMessage());
        }
    }

    public List<Partida> listarTodos() {
        List<Partida> partidas = new ArrayList<>();
        String sql = "SELECT p.*, c.nombre AS c_nombre, c.rol AS c_rol, c.valor AS c_valor "
                + "FROM partida p JOIN campeon c ON p.campeon_id = c.id";
        try {
            Connection conexion = ConexionBD.conectar();
            Statement st = conexion.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet resultado = st.executeQuery(sql);
            resultado.beforeFirst();
            System.out.println("Partida encontrada");
            while (resultado.next()) {
                Campeon c = new Campeon(resultado.getString("c_nombre"), resultado.getString("c_rol"), resultado.getInt("c_valor"));
                c.setId(resultado.getInt("campeon_id"));
                Partida p;
                String tipo = resultado.getString("tipo");
                LocalDate fecha = resultado.getDate("fecha").toLocalDate();
                int duracionMIN = resultado.getInt("duracion_min");
                boolean victoria = resultado.getBoolean("victoria");
                int kills = resultado.getInt("kills");
                int deaths = resultado.getInt("deaths");
                int assists = resultado.getInt("assists");
                if (PartidaClasificatoria.TIPO.equals(tipo)) {

                    String cola = resultado.getString("cola");
                    int lpCambio = resultado.getInt("lp_cambio");
                    p = new PartidaClasificatoria(cola, lpCambio, c, fecha, duracionMIN, victoria, kills, deaths, assists);

                } else {
                    String modo = resultado.getString("modo");
                    p = new PartidaNormal(modo, c, fecha, duracionMIN, victoria, kills, deaths,  assists);
                }
                p.setId(resultado.getInt("id"));
                partidas.add(p);

                
            }

        } catch (Exception e) {
            System.out.println("No se ha podido establecer conexion con la base de datos" + e.getMessage());
        }
        return partidas;
        
    }
    public Partida buscar(int id){
        String cadenaSQL = "SELECT * FROM partida WHERE id = ?";
        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement comandoSQL = conexion.prepareStatement(cadenaSQL);
            comandoSQL.setInt(1, id);
            ResultSet resultado= comandoSQL.executeQuery();
            if(resultado.next()){
                Partida p;  
                
                 Campeon c = campeonDAO.buscarID(resultado.getInt("campeon_id"));
                    
                    String tipo = resultado.getString("tipo");
                LocalDate fecha = resultado.getDate("fecha").toLocalDate();
                int duracionMIN = resultado.getInt("duracion_min");
                boolean victoria = resultado.getBoolean("victoria");
                int kills = resultado.getInt("kills");
                int deaths = resultado.getInt("deaths");
                int assists = resultado.getInt("assists");
                if (PartidaClasificatoria.TIPO.equals(tipo)) {

                    String cola = resultado.getString("cola");
                    int lpCambio = resultado.getInt("lp_cambio");
                    p = new PartidaClasificatoria(cola, lpCambio, c, fecha, duracionMIN, victoria, kills, deaths, assists);

                } else {
                    String modo = resultado.getString("modo");
                    p = new PartidaNormal(modo, c, fecha, duracionMIN, victoria, kills, deaths,  assists);
                }
                p.setId(resultado.getInt("id"));
              return p;
              
            }
               
            
            
        } catch (Exception e) {
            System.out.println("Se ha producido un error en la base de Datos" + e.getMessage());
            
            
        }
        return null;
    }
    public List<Partida> buscar(String campeon){
        List<Partida> partidas = new ArrayList<>();
       String sql = "SELECT p.*, c.nombre AS c_nombre, c.rol AS c_rol, c.valor AS c_valor "

                + "FROM partida p JOIN campeon c ON p.campeon_id = c.id WHERE c.nombre = ?";
        try {
            Connection conexion = ConexionBD.conectar();
            PreparedStatement comandoSQL = conexion.prepareStatement(sql);
            comandoSQL.setString(1, campeon);
            ResultSet resultado = comandoSQL.executeQuery();
            while(resultado.next()){
                Campeon c = new Campeon(resultado.getString("c_nombre"), resultado.getString("c_rol"), resultado.getInt("c_valor"));
                c.setId(resultado.getInt("campeon_id"));
                Partida p;
                String tipo = resultado.getString("tipo");
                
                LocalDate fecha = resultado.getDate("fecha").toLocalDate();
                int duracionMIN = resultado.getInt("duracion_min");
                boolean victoria = resultado.getBoolean("victoria");
                int kills = resultado.getInt("kills");
                int deaths = resultado.getInt("deaths");
                int assists = resultado.getInt("assists");
                if(PartidaClasificatoria.TIPO.equals(resultado.getString("tipo"))){
                    String cola = resultado.getString("cola");
                    int lpCambio = resultado.getInt("lp_cambio");
                    p = new PartidaClasificatoria(cola, lpCambio, c, fecha, duracionMIN, victoria, kills, deaths, assists);
                   }else{
                    String modo = resultado.getString("modo");
                    p = new PartidaNormal(modo, c, fecha, duracionMIN, victoria, kills, deaths,  assists);
                   
                   
                }
             p.setId(resultado.getInt("id"));
             partidas.add(p);
            }
        }catch(Exception e){
            System.out.println("No sw ha podido establecer conexion con la base de datos" + e.getMessage());
            
            
        }
       
        
      return partidas;
    }
    public List<Partida> buscar(double kdaMin, double kdaMax){
        List<Partida> partidas = new ArrayList<>();
        for(Partida p: listarTodos()){
            double kda = p.calcularKDA();
            if(kda >= kdaMin && kda<= kdaMax){
              partidas.add(p);
                
            }
                
                }
        return partidas;
    }
    public boolean actualizar (Partida p){
        String cadenaSQL = "UPDATE partida SET fecha = ?, duracion_min = ?, victoria = ?, kills = ?, deaths = ?, assists = ?, cola = ?, lp_cambio = ?, modo = ? WHERE id = ?";
        
        try{
          Connection conexion = ConexionBD.conectar();
          PreparedStatement comandoSQL = conexion.prepareStatement(cadenaSQL); 
          comandoSQL.setDate(1,Date.valueOf(p.getFecha()) );
          comandoSQL.setInt(2, p.getDuracionMIN());
          comandoSQL.setBoolean(3, p.getVictoria());
          comandoSQL.setInt(4, p.getKills());
          comandoSQL.setInt(5, p.getDeaths());
          comandoSQL.setInt(6, p.getAssists());
          if( p instanceof PartidaClasificatoria){
            PartidaClasificatoria pc = (PartidaClasificatoria) p;
            comandoSQL.setString( 7 , pc.getCola());
            comandoSQL.setInt(8, pc.getLpCambio());
            comandoSQL.setNull(9, Types.VARCHAR);
            
            } else {
              PartidaNormal pn = (PartidaNormal) p;
              comandoSQL.setNull(7, Types.VARCHAR);
              comandoSQL.setNull(8, Types.INTEGER);
              comandoSQL.setString(9, pn.getModo());
             
              
            } 
          comandoSQL.setInt(10, p.getId());
          return comandoSQL.executeUpdate() > 0;
        }catch(Exception e){
            System.out.println("No se ha podido establecer conexion con la base de datos" + e.getMessage());
        }
       return false;
    }
    public boolean eliminar(int id){
        String cadenaSQL = "DELETE FROM partida WHERE id = ?";
        try{
            Connection conexionBD = ConexionBD.conectar();
            PreparedStatement comandoSQL = conexionBD.prepareStatement(cadenaSQL);
            comandoSQL.setInt(1,id);
            
            return comandoSQL.executeUpdate()> 0;
        }catch(Exception e){
            System.out.println("Tostadora quemada" + e.getMessage());
            
        }
        return false;
        
        
    }
    
} 


    // son las cinco y cuarto, no he comido , muchas gracias

