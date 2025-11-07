<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Página de Inicio - Lab 10</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            display: flex;
            align-items: center;
            justify-content: center;
            min-height: 100vh;
            background-color: #f8f9fa;
        }
        .nav-card {
            background: #fff;
            border-radius: 0.75rem;
            box-shadow: 0 4px 12px rgba(0,0,0,0.05);
            padding: 2.5rem;
            width: 100%;
            max-width: 400px;
        }
    </style>
</head>
<body>

<div class="nav-card text-center">
    <h1 class="text-primary fw-bold mb-4">Lab 10</h1>
    <p class="text-muted mb-4">Seleccione el módulo al que desea ingresar:</p>

    <div class="d-grid gap-3">
        <a href="<%=ctx%>/EventoServlet?accion=verEventos" class="btn btn-primary btn-lg">
            Gestión de Eventos
        </a>

        <a href="<%=ctx%>/TicketServlet?accion=verTickets" class="btn btn-success btn-lg">
            Gestión de Tickets
        </a>

        <a href="<%=ctx%>/ReservaServlet?accion=listar" class="btn btn-info btn-lg text-white">
            Gestión de Reservas
        </a>
    </div>
</div>

</body>
</html>