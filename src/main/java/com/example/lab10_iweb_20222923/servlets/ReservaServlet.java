package com.example.lab10_iweb_20222923.servlets;

import com.example.lab10_iweb_20222923.daos.EventosDao;
import com.example.lab10_iweb_20222923.daos.ReservaDao;
import com.example.lab10_iweb_20222923.daos.TicketsDao;
import com.example.lab10_iweb_20222923.daos.UsuarioDao;
import com.example.lab10_iweb_20222923.dtos.*;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;

@WebServlet(name="ReservaServlet", value="/ReservaServlet")
public class ReservaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if(accion==null){
            accion = "listar";
        }

        ReservaDao reservaDao = new ReservaDao();
        EventosDao eventosDao = new EventosDao();
        UsuarioDao usuariosDao = new UsuarioDao();
        TicketsDao ticketsDao = new TicketsDao();

        switch (accion) {
            case "listar":
                request.setAttribute("listaReservas", reservaDao.listarReservas());
                request.getRequestDispatcher("/WEB-INF/views/reservas.jsp").forward(request, response);
                break;

            case "crear":

                request.setAttribute("eventosSelector", eventosDao.selectorEventos());
                request.setAttribute("usuariosSelector", usuariosDao.selectorUsuarios());


                String idEventoStr = request.getParameter("idEvento");
                if (idEventoStr != null && !idEventoStr.isEmpty()) {

                    int idEvento = Integer.parseInt(idEventoStr);
                    request.setAttribute("ticketsSelector", ticketsDao.listarTicketsPorEvento(idEvento));

                    CreacionReservaDto formDto = new CreacionReservaDto();
                    formDto.setIdEvento(idEvento);
                    request.setAttribute("reservaForm", formDto);

                }

                request.getRequestDispatcher("/WEB-INF/forms/formReserva.jsp").forward(request, response);
                break;


        }


    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String accion = request.getParameter("accion");

        String msg="";
        if(accion.equals("crear")){
            CreacionReservaDto newRe =  new CreacionReservaDto();
            ReservaDao rdao = new ReservaDao();
            newRe.setIdEvento(Integer.parseInt(request.getParameter("idEvento")));
            newRe.setIdUsuario(Integer.parseInt(request.getParameter("idUsuario")));
            newRe.setIdTicketTipo(Integer.parseInt(request.getParameter("idTipoTicket")));
            newRe.setCantidad(Integer.parseInt(request.getParameter("cantidad")));

            //validaciones
            StringBuilder errores = new StringBuilder();
            TicketsDao tdao = new TicketsDao();
            EventosDao edao = new EventosDao();
            UsuarioDao udao = new UsuarioDao();

            int cupoDisp = tdao.obtenerCupoDisponible(newRe.getIdTicketTipo());
            LocalDate fechaEvento = tdao.obtenerFechaEventoPorTicket(newRe.getIdEvento());


            if(cupoDisp<0){
                errores.append("• El cupo disponible debe ser mayor a 0.<br>");
            }



            if (errores.length()==0) {
                ReservaValidacionDto datos = tdao.obtenerDetallesParaValidacion(newRe.getIdTicketTipo());
                if (datos == null) {
                    errores.append("El ticket seleccionado no existe o es inválido.<br>");
                } else {
                    if (newRe.getCantidad() > datos.getCupoDisponible()) {
                        errores.append("No hay cupo suficiente. Solo quedan " + datos.getCupoDisponible() + " tickets.<br>");
                    }
                    if (datos.getCupoDisponible() == 0) {
                        errores.append("Tickets agotados para esta categoría.<br>");
                    }
                    if (datos.getFechaEvento().isBefore(LocalDate.now())) {
                        errores.append("No se puede reservar, el evento ya ha pasado.<br>");
                    }
                }
            }

            if (errores.length()==0) {
                int nuevoCupo = tdao.obtenerDetallesParaValidacion(newRe.getIdTicketTipo()).getCupoDisponible() - newRe.getCantidad();

                boolean exitoReserva = rdao.crearReserva(newRe);
                boolean exitoCupo = tdao.actualizarCupo(newRe.getIdTicketTipo(), nuevoCupo);

                if (exitoReserva && exitoCupo) {
                    msg = "success|Reserva creada exitosamente.";
                } else {
                    msg = "error|Hubo un error al guardar la reserva o actualizar el cupo.";
                }

                response.sendRedirect(request.getContextPath() + "/ReservaServlet?accion=listar&statusMessage=" + URLEncoder.encode(msg, StandardCharsets.UTF_8));

            } else {
                request.setAttribute("errors", errores);
                request.setAttribute("reservaForm", newRe);
                request.setAttribute("eventosSelector", edao.selectorEventos());
                request.setAttribute("usuariosSelector", udao.selectorUsuarios());

                if (newRe.getIdEvento() > 0) {
                    request.setAttribute("ticketsSelector", tdao.listarTicketsPorEvento(newRe.getIdEvento()));
                }
                RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/forms/formReserva.jsp");
                rd.forward(request, response);

            }



        } else if (accion.equals("delete")) {
            String idItemStr = request.getParameter("idReserva");

            try {
                int idItem = Integer.parseInt(idItemStr);
                ReservaDao rdao = new ReservaDao();
                if (rdao.cancelarReserva(idItem)) {
                    msg = "success|Reserva cancelada exitosamente.";
                } else {
                    msg = "error|No se pudo cancelar la reserva.";
                }
            } catch (NumberFormatException e) {
                msg = "error|ID de reserva inválido o no proporcionado.";
            }

            response.sendRedirect(request.getContextPath() + "/ReservaServlet?accion=listar&statusMessage=" + URLEncoder.encode(msg, StandardCharsets.UTF_8));
            return;
        }
    }

}

