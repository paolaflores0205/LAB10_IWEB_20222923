<%@ page import="java.net.URLDecoder" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<jsp:useBean id="listaTickets" scope="request" type="java.util.ArrayList<ListadoTicketsDto>"/>

<%@ page import="com.example.lab10_iweb_20222923.dtos.ListadoTicketsDto" %>

<%
    String ctx = request.getContextPath();
    String statusMessageEncoded = request.getParameter("statusMessage");
    String statusMessage = null;


    if (statusMessageEncoded != null) {
        try {

            statusMessage = URLDecoder.decode(statusMessageEncoded, "UTF-8");
        } catch (Exception e) {
            statusMessage = "error|Error al leer el mensaje.";
        }
    }

%>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tickets</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>

        body{ min-height:100vh; background:#f8f9fa; overflow-x:hidden; }


        .sidebar{
            position:fixed; top:0; left:0; bottom:0;
            width:280px; background:#212529; color:#fff;
            z-index:1000; transition:width .25s ease;
            overflow-y:auto; display:flex; flex-direction:column;
        }
        .sidebar.collapsed{ width:80px; }
        .sidebar .brand{ padding:1rem 1.25rem; display:flex; align-items:center; gap:.75rem; }
        .sidebar .brand .toggle{ border:0; background:#0d6efd; color:#fff; padding:.5rem .6rem; border-radius:.5rem; }
        .sidebar .nav-link{ color:#d6d6d6; }
        .sidebar .nav-link:hover,.sidebar .nav-link:focus{ background:#0d6efd; color:#fff; }
        .sidebar .dropdown-menu{ background:#2b3035; }
        .sidebar .dropdown-item{ color:#fff; }
        .sidebar .dropdown-item:hover{ background:#0d6efd; }
        .sidebar.collapsed .text-label{ display:none; }


        .content{
            margin-left:280px; transition:margin-left .25s ease;
            padding:2rem 1rem; min-height:100vh;
        }
        .content.collapsed{ margin-left:80px; }


        .page-wrap{ max-width:1100px; margin:0 auto; }

        .titulo-principal{ font-size:2.25rem; }
        .btn-personalizado{ background:#1872a2; color:#fff; border-color:transparent; }
        .btn-personalizado:hover{ background:#104b6b; color:#fff; }


        .topbar{
            position:fixed; top:0; left:0; right:0; height:56px;
            background:#fff; border-bottom:1px solid #e5e7eb;
            display:flex; align-items:center; padding:.5rem .75rem; z-index:1100;
        }
        .topbar-logo{ height:28px; width:auto; }


        @media (max-width: 767.98px){
            .sidebar{
                left:-280px; width:280px;
                display:flex !important;
            }
            .sidebar.show{ left:0; }
            .content{ margin-left:0; padding:1rem; padding-top:72px; }
            .page-wrap{ max-width:100%; }
            .titulo-principal{ font-size:1.8rem; text-align:center; }

            .table{ font-size:.9rem; }

            .table thead th:nth-child(3),
            .table tbody td:nth-child(3){ display:none; }
            .table thead th:nth-child(7),
            .table tbody td:nth-child(7){ display:none; }
        }
    </style>
</head>
<body>
<jsp:include page="/sidebar.jsp" />
<main id="main" class="content">
    <div class="page-wrap">

        <h1 class="text-primary fw-bold titulo-principal mb-3">Lista de Tickets</h1>

        <% if (statusMessage != null && !statusMessage.isEmpty()) {
            String[] parts = statusMessage.split("\\|", 2);
            String status = parts.length>0 ? parts[0] : "success";
            String msg    = parts.length>1 ? parts[1] : "";
            String alertClass = "success".equalsIgnoreCase(status) ? "alert-success" : "alert-danger";
        %>
        <div class="alert <%=alertClass%> alert-dismissible fade show" role="alert">
            <%= msg %>
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
        <% } %>

        <div class="d-flex justify-content-between align-items-center mb-3">


            <a href="<%=request.getContextPath()%>/TicketServlet?accion=crear" class="btn btn-success">
                <i class="bi bi-plus-circle"></i> Crear tipo de ticket ➕
            </a>
        </div>

        <div class="table-responsive">
            <table class="table table-striped align-middle">
                <thead class="table-light">
                <tr>
                    <th style="width:10%">Título del Evento</th>
                    <th style="width:20%">Descripción</th>
                    <th style="width:10%">Fecha</th>
                    <th style="width:10%">Lugar</th>
                    <th style="width:10%">Nombre Ticket</th>
                    <th style="width:10%">Precio</th>
                    <th style="width:10%">Cupo Disponible</th>
                    <th style="width:10%">Acciones</th>
                </tr>
                </thead>
                <tbody>
                <%
                    if (listaTickets == null || listaTickets.isEmpty()) {
                %>
                <tr>
                    <td colspan="9" class="text-center text-muted py-4">
                        No hay productos registrados.
                    </td>
                </tr>
                <%
                } else {
                    for (ListadoTicketsDto t : listaTickets) {
                %>
                <tr>
                    <td><%= t.getTitloEvento() %></td>
                    <td><%= t.getDescripcionEvento() %></td>
                    <td><%= t.getFechaEvento() %></td>
                    <td><%= t.getLugarEvento() %></td>
                    <td><%= t.getNombreTocket() %></td>
                    <td><%=t.getPrecio()%></td>
                    <td><%= t.getCupoDisponible() %></td>
                    <td>

                        <div class="d-flex gap-3">

                            <form method="post" action="<%=ctx%>/TicketServlet?accion=delete" class="m-0 p-0">

                                <input type="hidden" name="idTicket" value="<%= t.getIdTicket()%>">
                                <button type="submit" class="btn btn-link p-0 m-0" style="text-decoration:none;">Eliminar</button>
                            </form>

                        </div>

                    </td>
                </tr>
                <%
                        }
                    }
                %>
                </tbody>
            </table>
        </div>

    </div>
</main>


</body>
</html>
