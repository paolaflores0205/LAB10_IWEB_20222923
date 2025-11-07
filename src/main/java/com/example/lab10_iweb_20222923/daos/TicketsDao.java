package com.example.lab10_iweb_20222923.daos;

import com.example.lab10_iweb_20222923.dtos.*;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class TicketsDao extends BaseDao {

    public ArrayList<ListadoTicketsDto> listarTickets(){
        ArrayList<ListadoTicketsDto> lista = new ArrayList<>();

        String sql = """
                select e.titulo,
                e.descripcion,
                e.fecha,
                e.lugar,
                ti.nombre,
                ti.precio,
                ti.cupo_disponible,
                ti.id_ticket_tipo
                from ticket_tipo ti
                inner join evento e on ti.id_evento = e.id_evento;
                """;

        try(Connection conn = this.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql)){

            while(rs.next()){
                ListadoTicketsDto tickets = new ListadoTicketsDto();
                tickets.setTitloEvento(rs.getString(1));
                tickets.setDescripcionEvento(rs.getString(2));
                tickets.setFechaEvento(LocalDate.parse(rs.getString(3)));
                tickets.setLugarEvento(rs.getString(4));
                tickets.setNombreTocket(rs.getString(5));
                tickets.setPrecio(rs.getDouble(6));
                tickets.setCupoDisponible(rs.getInt(7));
                tickets.setIdTicket(rs.getInt(8));

                lista.add(tickets);

            }

        }catch (SQLException e){
            e.printStackTrace();
            return null;
        }
        return lista;
    }


    public boolean crearTicket(CreacionTicketsDto t){
       String sql = """
                    insert into  ticket_tipo(id_evento, nombre, precio, cupo_total, cupo_disponible)
                    values(?,?,?,?,?);
                    """;
       boolean exito = false;
       try(Connection conn = this.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

           ps.setInt(1,t.getIdEvento());
           ps.setString(2,t.getNombre());
           ps.setDouble(3,t.getPrecio());
           ps.setInt(4,t.getCupoTotal());
           ps.setInt(5,t.getCupoDisponible());
           ps.executeUpdate();
           exito = true;


       }catch (SQLException e){
           e.printStackTrace();

       }
       return exito;
    }

    public ArrayList<TipoDeTicketSelector> selectorTipoTicket(){
        ArrayList<TipoDeTicketSelector> lista=new ArrayList<>();

        String sql = """
                     select id_usuario, concat(nombres,' ',apellidos)
                     from usuario
                     order by apellidos, nombres;
                     """;

        try(Connection conn = this.getConnection();
            Statement s = conn.createStatement();
            ResultSet rs = s.executeQuery(sql)){

            while(rs.next()){
                TipoDeTicketSelector ti = new TipoDeTicketSelector();
                ti.setIdTicketTipo(rs.getInt(1));
                ti.setNombre(rs.getString(2));
                lista.add(ti);
            }

        }catch(SQLException e){
            e.printStackTrace();
            return null;
        }
        return lista;
    }

    public boolean eliminarTicket(int idTicketTipo) {

        String sql = "delete from ticket_tipo where id_ticket_tipo = ?";
        boolean exito = false;

        try (Connection conn = this.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idTicketTipo);
            ps.executeUpdate();
            exito = true;

        } catch (SQLException e) {
            e.printStackTrace();

        }
        return exito;
    }

    public int obtenerCupoDisponible(int idTicketTipo) {
        int cupo = -1; // -1 indica error o no encontrado
        String sql = "select cupo_disponible from ticket_tipo where id_ticket_tipo = ?";
        try (Connection conn = this.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idTicketTipo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    cupo = rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cupo;
    }

    public LocalDate obtenerFechaEventoPorTicket(int idEvento) {
        LocalDate fecha = null;
        String sql = "select e.fecha from evento e inner join ticket_tipo tt on e.id_evento = tt.id_evento where tt.id_ticket_tipo = ?";
        try (Connection conn = this.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idEvento);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    fecha = rs.getDate(1).toLocalDate();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return fecha;
    }

    public ArrayList<TipoDeTicketSelector> listarTicketsPorEvento(int idEvento) {
        ArrayList<TipoDeTicketSelector> lista = new ArrayList<>();
        String sql = "SELECT id_ticket_tipo, nombre FROM ticket_tipo WHERE id_evento = ? ORDER BY nombre";

        try (Connection conn = this.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idEvento);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    TipoDeTicketSelector dto = new TipoDeTicketSelector();
                    dto.setIdTicketTipo(rs.getInt(1));
                    dto.setNombre(rs.getString(2));
                    lista.add(dto);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public ReservaValidacionDto obtenerDetallesParaValidacion(int idTicketTipo) {
        ReservaValidacionDto dto = null;
        String sql = """
                select tt.cupo_disponible, e.fecha from ticket_tipo tt 
                join evento e on tt.id_evento = e.id_evento 
                where tt.id_ticket_tipo = ?;
                """;

        try (Connection conn = this.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idTicketTipo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    dto = new ReservaValidacionDto();
                    dto.setCupoDisponible(rs.getInt(1));
                    dto.setFechaEvento(rs.getDate(2).toLocalDate());
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dto;
    }


    public boolean actualizarCupo(int idTicketTipo, int nuevoCupo) {
        String sql = "update ticket_tipo set cupo_disponible = ? where id_ticket_tipo = ?;";
        try (Connection conn = this.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, nuevoCupo);
            ps.setInt(2, idTicketTipo);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }





}
