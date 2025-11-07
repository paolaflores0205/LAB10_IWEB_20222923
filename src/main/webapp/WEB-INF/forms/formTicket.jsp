<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.time.LocalDate" %>
<%@ page import="com.example.lab10_iweb_20222923.dtos.EventoSelectorDto" %>
<%@ page import="com.example.lab10_iweb_20222923.dtos.CreacionTicketsDto" %>
<jsp:useBean id="eventosSelector" scope="request" type="java.util.ArrayList<com.example.lab10_iweb_20222923.dtos.EventoSelectorDto>"/>
<%
    StringBuilder errors = (StringBuilder) request.getAttribute("errors");
    String ctx = request.getContextPath();
    String hoy = LocalDate.now().toString();

    CreacionTicketsDto ticketForm = (CreacionTicketsDto) request.getAttribute("ticketForm");
    if(ticketForm==null){
        ticketForm = new CreacionTicketsDto();
    }
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Crear Ticket</title>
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


        .page-wrap{ max-width:800px; margin:0 auto; }

        .titulo-principal{ font-size:2.2rem; }
        .form-card{ background:#fff; border:1px solid #e9ecef; border-radius:.75rem; padding:1.5rem; }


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
        }
    </style>
</head>
<body>
<jsp:include page="/sidebar.jsp" />
<main id="main" class="content">
    <div class="page-wrap">
        <h1 class="text-primary fw-bold titulo-principal mb-3">Crear Tipo de Ticket</h1>
        <% if (errors != null) { %>
        <div class="alert alert-danger" role="alert"><%= errors %></div>
        <% } %>

        <div class="form-card">
            <form action="<%=ctx%>/TicketServlet" method="post" novalidate>
                <input type="hidden" name="accion" value="crear">

                <div class="row g-3">
                    <div class="col-12 col-md-6">
                        <label for="idEvento" class="form-label">Evento:</label>
                        <select name="idEvento" required class="form-select">

                            <option value="" <%= (ticketForm.getIdEvento() == 0) ? "selected" : "" %> disabled>
                                -- Seleccione un evento --
                            </option>
                            <%
                                Integer selectedEventoId = ticketForm.getIdEvento();
                                for (EventoSelectorDto ev : eventosSelector){
                                    String selectedAttr = "";
                                    if (selectedEventoId != null && ev.getIdEvento() == selectedEventoId) {
                                        selectedAttr = "selected";
                                    }
                            %>
                            <option value="<%=ev.getIdEvento()%>" <%=selectedAttr%>>
                                <%=ev.getTituloEvento()%>
                            </option>
                            <%}%>
                        </select>

                    </div>

                    <div class="col-12 col-md-6">
                        <label for ="nombre" class="form-label">Nombre:</label>
                        <input type="text" class="form-control" name="nombre" required
                               value="<%= (ticketForm.getNombre() != null) ?  ticketForm.getNombre():""%>">
                    </div>

                    <div class="col-12 col-md-6">
                        <label for="price" class="form-label">Precio:</label>
                        <input type="number" class="form-control" id="price" name="price"
                               min="0" required
                               value="<%= (ticketForm.getPrecio() != 0.0) ? ticketForm.getPrecio():"" %>">
                    </div>

                    <div class="col-12 col-md-6">
                        <label for="cupoTotal" class="form-label">Cupo total:</label>
                        <input type="number" class="form-control" id="cupoTotal" name="cupoTotal"
                               min="0" step="1" required
                               value="<%= (ticketForm.getCupoTotal() !=0)?ticketForm.getCupoTotal():""%>">
                    </div>

                    <div class="col-12 col-md-6">
                        <label for="cupoDisponible" class="form-label">Cupo disponible:</label>
                        <input type="number" class="form-control" id="cupoDisponible" name="cupoDisponible"
                               min="0" step="1" required
                               value="<%= (ticketForm.getCupoDisponible() != 0) ? ticketForm.getCupoDisponible():"" %>">
                    </div>







                </div>

                <div class="d-flex justify-content-end mt-4">
                    <a href="<%=ctx%>/TicketServlet?accion=verTickets" class="btn btn-outline-secondary me-2">Cancelar</a>
                    <button type="submit" class="btn btn-primary">Guardar</button>
                </div>
            </form>
        </div>
    </div>
</main>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"></script>
<script>

    const btn = document.getElementById('btnToggle');
    const sidebar = document.getElementById('sidebar');
    const main = document.getElementById('main');
    if (btn && sidebar && main) {
        btn.addEventListener('click', () => {
            sidebar.classList.toggle('collapsed');
            main.classList.toggle('collapsed');
        });
    }


    const btnMobile = document.getElementById('btnMobileMenu');
    if (btnMobile && sidebar) {
        btnMobile.addEventListener('click', () => {
            sidebar.classList.toggle('show');
        });
    }
</script>
</body>
</html>
