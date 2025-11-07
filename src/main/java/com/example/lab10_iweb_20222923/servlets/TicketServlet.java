package com.example.lab10_iweb_20222923.servlets;

import com.example.lab10_iweb_20222923.daos.*;
import com.example.lab10_iweb_20222923.dtos.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

@WebServlet(name="TicketServlet", value="/TicketServlet")
public class TicketServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accion = request.getParameter("accion");



        if(accion ==null || accion.isEmpty() || "verTickets".equals(accion)){
            TicketsDao tdao = new TicketsDao();
            ArrayList<ListadoTicketsDto> listaTickets = tdao.listarTickets();
            request.setAttribute("listaTickets", listaTickets);
            request.getRequestDispatcher("/WEB-INF/views/tickets.jsp").forward(request, response);
            return;

        } else if ("crear".equals(accion)) {
            EventosDao edao = new EventosDao();

            request.setAttribute("eventosSelector",edao.selectorEventos());
            request.getRequestDispatcher("/WEB-INF/forms/formTicket.jsp").forward(request, response);
            return;
        }


        response.sendRedirect(request.getContextPath()+"/TicketServlet?accion=verTickets");


    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String accion = request.getParameter("accion");

        String msg="";
        if(accion.equals("crear")){
            CreacionTicketsDto newTicket = new CreacionTicketsDto();
            TicketsDao tdao = new TicketsDao();
            newTicket.setIdEvento(Integer.parseInt(request.getParameter("idEvento")));
            newTicket.setNombre(request.getParameter("nombre"));
            newTicket.setPrecio(Double.parseDouble(request.getParameter("price")));
            newTicket.setCupoTotal(Integer.parseInt(request.getParameter("cupoTotal")));
            newTicket.setCupoDisponible(Integer.parseInt(request.getParameter("cupoDisponible")));

            //validaciones
            StringBuilder errores = new StringBuilder();

            if(newTicket.getPrecio()<0){
                errores.append("• El precio debe ser mayor a 0.<br>");
            }
            if(newTicket.getCupoTotal()<0){
                errores.append("• El cupo total debe ser mayor a 0.<br>");
            }
            if(newTicket.getCupoDisponible()<0){
                errores.append("• El cupo disponible debe ser mayor a 0.<br>");
            }
            if(newTicket.getCupoDisponible()>newTicket.getCupoTotal()){
                errores.append("• El cupo disponible debe ser menor o igual al cupo total.<br>");
            }

            if(errores.isEmpty()){
                tdao.crearTicket(newTicket);
                msg = "success|Ticket creado exitosamente";
            }else{
                request.setAttribute("errors", errores);
                request.setAttribute("ticketForm", newTicket);

                EventosDao edao = new EventosDao();
                request.setAttribute("eventosSelector",edao.selectorEventos());

                request.getRequestDispatcher("/WEB-INF/forms/formTicket.jsp").forward(request, response);
                return;
            }


        }else if(accion.equals("delete")){

            String idTicketStr = request.getParameter("idTicket");
            try {
                int idTicket = Integer.parseInt(idTicketStr);
                TicketsDao tdao = new TicketsDao();
                boolean exito = tdao.eliminarTicket(idTicket);

                if(exito){
                    msg = "success|Ticket eliminado exitosamente";
                }else{
                    msg = "error|Error al eliminar ticket";
                }
            } catch (NumberFormatException e) {
                msg = "error|ID de ticket inválido.";
            }
        }

        response.sendRedirect(request.getContextPath()+"/TicketServlet?accion=verTickets&statusMessage="+
                URLEncoder.encode(msg, StandardCharsets.UTF_8.toString()));


    }

}
