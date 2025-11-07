package com.example.lab10_iweb_20222923.servlets;

import com.example.lab10_iweb_20222923.daos.EventosDao;
import com.example.lab10_iweb_20222923.daos.TicketsDao;
import com.example.lab10_iweb_20222923.dtos.CreacionEventoDto;
import com.example.lab10_iweb_20222923.dtos.CreacionTicketsDto;
import com.example.lab10_iweb_20222923.dtos.ListadoEventosDto;
import com.example.lab10_iweb_20222923.dtos.ListadoTicketsDto;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

@WebServlet(name="EventoServlet", value="/EventoServlet")
public class EventoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accion = request.getParameter("accion");



        if(accion ==null || accion.isEmpty() || "verEventos".equals(accion)){
            EventosDao edao = new EventosDao();
            ArrayList<ListadoEventosDto> listaEventos = edao.listarEventos();
            request.setAttribute("listaEventos", listaEventos);
            request.getRequestDispatcher("/WEB-INF/views/eventos.jsp").forward(request, response);
            return;

        } else if ("crear".equals(accion)) {
            request.getRequestDispatcher("/WEB-INF/forms/formEvento.jsp").forward(request, response);
            return;
        }


        response.sendRedirect(request.getContextPath()+"/EventoServlet?accion=verEventos");


    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String accion = request.getParameter("accion");

        String msg="";
        if(accion.equals("crear")){
            CreacionEventoDto newEv =  new CreacionEventoDto();
            EventosDao edao = new EventosDao();
            newEv.setTitulo(request.getParameter("titulo"));
            newEv.setDescripcion(request.getParameter("descripcion"));
            String fechaStr =  request.getParameter("fecha");
            //newEv.setFechaEvento(LocalDate.parse(request.getParameter("fecha")));
            newEv.setLugar(request.getParameter("lugar"));

            //validaciones
            StringBuilder errores = new StringBuilder();

            if(newEv.getTitulo() == null || newEv.getTitulo().isEmpty()){
                errores.append("• Titulo no puede ser vacio.<br>");
            }
            if (newEv.getLugar() == null || newEv.getLugar().isEmpty()){
                errores.append("• Lugar no puede ser vacio.<br>");
            }
            if(newEv.getDescripcion() == null || newEv.getDescripcion().isEmpty()){
                errores.append("• Descripcion no puede ser vacio.<br>");
            }

            if(fechaStr==null || fechaStr.trim().isEmpty()){
                errores.append("• Fecha es obligatoria.<br>");
            }else{

                LocalDate fechaEvento = LocalDate.parse(fechaStr);

                newEv.setFechaEvento(fechaEvento);

                if (fechaEvento.isBefore(LocalDate.now())) {
                    errores.append("• La fecha del evento no puede ser una fecha pasada.<br>");
                }
            }

            if(errores.isEmpty()){
                edao.crearEvento(newEv);
                msg = "success|Evento creado exitosamente";
            }else{
                request.setAttribute("errors", errores);
                request.setAttribute("eventForm", newEv);



                request.getRequestDispatcher("/WEB-INF/forms/formEvento.jsp").forward(request, response);
                return;
            }


        }else if(accion.equals("delete")){

            String idEventoStr = request.getParameter("idEvento");
            try {
                int idEvento = Integer.parseInt(idEventoStr);
                EventosDao edao = new EventosDao();
                boolean exito = edao.eliminarEvento(idEvento);

                if(exito){
                    msg = "success|Evento eliminado exitosamente";
                }else{
                    msg = "error|Error al eliminar evento";
                }
            } catch (NumberFormatException e) {
                msg = "error|ID de evento inválido.";
            }
        }

        response.sendRedirect(request.getContextPath()+"/EventoServlet?accion=verEventos&statusMessage="+
                URLEncoder.encode(msg, StandardCharsets.UTF_8.toString()));


    }
}
