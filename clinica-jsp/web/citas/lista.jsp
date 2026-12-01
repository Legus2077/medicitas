<%@ page pageEncoding="UTF-8"  contentType="text/html; charset=UTF-8" import="java.util.*, pe.edu.clinica.modelo.Cita" %>
<% String ctx = request.getContextPath(); %>
<%@ include file="/WEB-INF/cabecera.jsp" %>

<% String error = (String) request.getAttribute("error");
   if (error != null) { %>
    <div class="alert alert-danger"><%= error %></div>
<% } %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h2 class="h4 mb-0">Citas</h2>
    <div>
        <a class="btn btn-outline-success" href="<%= ctx %>/citas?accion=agenda">Agenda / AJAX</a>
        <a class="btn btn-success" href="<%= ctx %>/citas?accion=nuevo">Nueva cita</a>
    </div>
</div>

<div class="table-responsive">
<table class="table table-bordered table-hover bg-white align-middle">
    <thead class="table-light">
    <tr>
        <th>ID</th><th>Paciente</th><th>Médico</th><th>Fecha</th><th>Hora</th>
        <th>Estado</th><th>Motivo</th><th style="width:170px">Acciones</th>
    </tr>
    </thead>
    <tbody>
    <%
        List<Cita> lista = (List<Cita>) request.getAttribute("lista");
        if (lista == null) lista = Collections.emptyList();
        for (Cita c : lista) {
            String color = "secondary";
            if ("PROGRAMADA".equals(c.getEstado())) color = "primary";
            else if ("CONFIRMADA".equals(c.getEstado())) color = "info";
            else if ("ATENDIDA".equals(c.getEstado())) color = "success";
            else if ("CANCELADA".equals(c.getEstado())) color = "danger";
    %>
    <tr>
        <td><%= c.getId() %></td>
        <td><%= c.getPacienteNombre() %></td>
        <td><%= c.getMedicoNombre() %></td>
        <td><%= c.getFecha() %></td>
        <td><%= c.getHoraCorta() %></td>
        <td><span class="badge bg-<%= color %>"><%= c.getEstado() %></span></td>
        <td><%= c.getMotivo() == null ? "" : c.getMotivo() %></td>
        <td>
            <a class="btn btn-sm btn-outline-primary" href="<%= ctx %>/citas?accion=editar&id=<%= c.getId() %>">Editar</a>
            <a class="btn btn-sm btn-outline-danger" href="<%= ctx %>/citas?accion=eliminar&id=<%= c.getId() %>"
               onclick="return confirm('¿Eliminar esta cita?')">Eliminar</a>
        </td>
    </tr>
    <% } %>
    </tbody>
</table>
</div>

<%@ include file="/WEB-INF/pie.jsp" %>
