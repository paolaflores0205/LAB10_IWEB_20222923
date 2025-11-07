package com.example.lab10_iweb_20222923.daos;

import com.example.lab10_iweb_20222923.dtos.*;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class EventosDao extends BaseDao{
    public ArrayList<ListadoEventosDto> listarEventos(){
        ArrayList<ListadoEventosDto> lista = new ArrayList<>();

        String sql = """
                select  titulo, descripcion, fecha, lugar, id_evento from evento;
                """;

        try(Connection conn = this.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql)){

            while(rs.next()){
                ListadoEventosDto e = new ListadoEventosDto();
                e.setTituloEvento(rs.getString(1));
                e.setDescripEvento(rs.getString(2));
                e.setFechaEvento(LocalDate.parse(rs.getString(3)));
                e.setLugarEvento(rs.getString(4));
                e.setIdEvento(rs.getInt(5));




                lista.add(e);

            }

        }catch (SQLException e){
            e.printStackTrace();
            return null;
        }
        return lista;
    }


    public boolean crearEvento(CreacionEventoDto e){
        String sql = """
                    insert into evento (titulo, descripcion, fecha, lugar) 
                    values (?, ?, ?, ?);
                    """;
        boolean exito = false;
        try(Connection conn = this.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1,e.getTitulo());
            ps.setString(2,e.getDescripcion());
            ps.setObject(3,e.getFechaEvento());
            ps.setString(4,e.getLugar());
            ps.executeUpdate();
            exito = true;


        }catch (SQLException ex){
            ex.printStackTrace();

        }
        return exito;
    }

    public ArrayList<EventoSelectorDto> selectorEventos(){
        ArrayList<EventoSelectorDto> lista = new ArrayList<>();

        String sql = """
                select  id_evento, titulo from evento;
                """;

        try(Connection conn = this.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql)){

            while(rs.next()){
                EventoSelectorDto s = new EventoSelectorDto();
                s.setIdEvento(rs.getInt(1));
                s.setTituloEvento(rs.getString(2));

                lista.add(s);

            }

        }catch (SQLException e){
            e.printStackTrace();
            return null;
        }
        return lista;
    }

    public boolean eliminarEvento(int idEvento) {

        String sql = "delete from evento where id_evento = ?";
        boolean exito = false;

        try (Connection conn = this.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idEvento);
            ps.executeUpdate();
            exito = true;

        } catch (SQLException e) {
            e.printStackTrace();

        }
        return exito;
    }
}
