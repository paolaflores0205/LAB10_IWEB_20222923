<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ page import="java.util.Set" %>
<%@ page import="java.util.ArrayList" %>



<style>
    .sidebar {
        display: flex;
        flex-direction: column;
    }
    .sidebar .nav {
        flex-grow: 1;
    }
    .nav-category {
        padding: 0.5rem 0.75rem;
        font-size: 0.8rem;
        font-weight: 700;
        color: #adb5bd;
        text-transform: uppercase;
        display: block;
        margin-top: 0.5rem;
    }

    .nav .nav-link {
        color: #d6d6d6;
        transition: background-color 0.2s, color 0.2s;
    }
    .nav .nav-link:hover, .nav .nav-link.active {
        background-color: #0d6efd;
        color: #fff;
    }
    .nav .nav .nav-link {
        font-size: 0.9em;
        padding-left: 2rem;
    }
</style>

<aside class="sidebar" id="sidebar">
    <div class="brand">
        <button class="toggle" id="btnToggle" aria-label="Alternar menú">&#9776;</button>
        <span class="h5 mb-0 text-label">Eventos</span>
    </div>
    <hr class="text-secondary my-2">

    <ul class="nav nav-pills flex-column px-2">
        <li>
            <a href="<%=request.getContextPath()%>/TicketServlet" class="nav-link text-white">
                <span class="text-label">Tickets </span>
            </a>
        </li>

        <li>
            <a href="<%=request.getContextPath()%>/ReservaServlet" class="nav-link text-white">
                <span class="text-label">Reservas </span>
            </a>
        </li>

        <li>
            <a href="<%=request.getContextPath()%>/EventoServlet" class="nav-link text-white">
                <span class="text-label">Eventos </span>
            </a>
        </li>

    </ul>






</aside>

