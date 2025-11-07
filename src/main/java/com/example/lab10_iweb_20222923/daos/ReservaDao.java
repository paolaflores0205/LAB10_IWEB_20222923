package com.example.lab10_iweb_20222923.daos;

import com.example.lab10_iweb_20222923.dtos.CreacionReservaDto;
import com.example.lab10_iweb_20222923.dtos.CreacionTicketsDto;
import com.example.lab10_iweb_20222923.dtos.ListadoReservaDto;
import com.example.lab10_iweb_20222923.dtos.ListadoTicketsDto;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class ReservaDao extends BaseDao{

    public ArrayList<ListadoReservaDto> listarReservas(){
        ArrayList<ListadoReservaDto> lista = new ArrayList<>();

        String sql = """
                select e.titulo,
                e.fecha,
                concat(u.nombres,' ',u.apellidos),
                u.email,
                ti.nombre,
                ri.cantidad,
                ri.id_item
                from reserva_item ri 
                inner join usuario u on ri.id_usuario = u.id_usuario
                inner join ticket_tipo ti on ri.id_ticket_tipo = ti.id_ticket_tipo
                inner join evento e on ti.id_evento = e.id_evento;
                """;

        try(Connection conn = this.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql)){

            while(rs.next()){
                ListadoReservaDto r = new ListadoReservaDto();
                r.setTituloEvento(rs.getString(1));
                r.setFechaEvento(LocalDate.parse(rs.getString(2)));
                r.setUsuario(rs.getString(3));
                r.setEmail(rs.getString(4));
                r.setNombreTicket(rs.getString(5));
                r.setCantidadReservas(rs.getInt(6));
                r.setIdReserva(rs.getInt(7));


                lista.add(r);

            }

        }catch (SQLException e){
            e.printStackTrace();
            return null;
        }
        return lista;
    }


    public boolean crearReserva(CreacionReservaDto r){
        String sql = """
                    insert into  reserva_item(id_usuario, id_ticket_tipo, cantidad)
                    values(?,?,?);
                    """;
        boolean exito = false;
        try(Connection conn = this.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,r.getIdUsuario());
            ps.setInt(2,r.getIdTicketTipo());
            ps.setInt(3,r.getCantidad());
            ps.executeUpdate();
            exito = true;


        }catch (SQLException e){
            e.printStackTrace();

        }
        return exito;
    }

    public boolean cancelarReserva(int idItem) {

        String sql = "delete from reserva_item where id_item = ?";
        boolean exito = false;

        try (Connection conn = this.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idItem);
            ps.executeUpdate();
            exito = true;

        } catch (SQLException e) {
            e.printStackTrace();

        }
        return exito;
    }






}
