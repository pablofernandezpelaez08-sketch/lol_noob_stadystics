/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lol_noob_stadystics.persistencia;

import java.sql.*;
import java.time.LocalDate;
import lol_noob_stadystics.modelo.Partida;
import lol_noob_stadystics.modelo.PartidaClasificatoria;
import lol_noob_stadystics.modelo.PartidaNormal;

/**
 *
 * @author Usuario
 */
public class PartidaDAO {
    private final CampeonDAO campeonDAO = new CampeonDAO();
    
    public void insertarPartida (Partida p){
        if(p.getCampeon().getId()== 0){
            campeonDAO.insertar(p.getCampeon());
        }
        String sql = "SELECT p.*, c.nombre AS c_nombre, c.rol AS c_rol, c.valor AS c_valor "

                + "FROM partida p JOIN campeon c ON p.campeon_id = c.id";
        String sql = "INSERT INTO partida (tipo, campeon_id, fecha, duracion_min, victoria, kills, deaths, assists, cola, lp_cambio, modo) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        try{
            Connection conexion = ConexionBD.conectar();
            PreparedStatement comandoSQL = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            comandoSQL.setString(1, p.getTipo());
            comandoSQL.setInt(2 , p.getCampeon().getId());
            comandoSQL.setDate(3, Date.valueOf(p.getFecha()));
            comandoSQL.setInt(4, p.getDuracionMIN());
            comandoSQL.setBoolean(5, p.getVictoria());
            comandoSQL.setInt(6, p.getKills());
            comandoSQL.setInt(7, p.getDeaths());
            comandoSQL.setInt(8 , p.getAssists());
            if(p instanceof PartidaClasificatoria){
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
           if(rs.next()){
               p.setId(rs.getInt(1));
           }
            
        } catch(Exception e){
                    System.out.println("No se ha podido establecer conexion con la base" + e.getMessage());
                    }
        }
    }
    
   // son las cinco, no he comido , muchas gracias

