<%@ page pageEncoding="UTF-8"  contentType="text/html; charset=UTF-8" import="java.util.*, pe.edu.clinica.modelo.Paciente" %>
<% String ctx = request.getContextPath(); %>
<%@ include file="/WEB-INF/cabecera.jsp" %>

<% String error = (String) request.getAttribute("error");
   if (error != null) { %>
    <div class="alert alert-danger"><%= error %></div>
<% } %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h2 class="h4 mb-0">Pacientes</h2>
    <a class="btn btn-success" href="<%= ctx %>/pacientes?accion=nuevo">Nuevo paciente</a>
</div>

<div class="table-responsive">
<table class="table table-bordered table-hover bg-white align-middle">
    <thead class="table-light">
    <tr><th>ID</th><th>DNI</th><th>Nombres</th><th>Teléfono</th><th>Correo</th><th style="width:170px">Acciones</th></tr>
    </thead>
    <tbody>
    <%
        List<Paciente> lista = (List<Paciente>) request.getAttribute("lista");
        if (lista == null) lista = Collections.emptyList();
        for (Paciente p : lista) {
    %>
    <tr>
        <td><%= p.getId() %></td>
        <td><%= p.getDni() %></td>
        <td><%= p.getNombres() %></td>
        <td><%= p.getTelefono() == null ? "" : p.getTelefono() %></td>
        <td><%= p.getCorreo() == null ? "" : p.getCorreo() %></td>
        <td>
            <a class="btn btn-sm btn-outline-primary" href="<%= ctx %>/pacientes?accion=editar&id=<%= p.getId() %>">Editar</a>
            <a class="btn btn-sm btn-outline-danger" href="<%= ctx %>/pacientes?accion=eliminar&id=<%= p.getId() %>"
               onclick="return confirm('¿Eliminar este paciente?')">Eliminar</a>
        </td>
    </tr>
    <% } %>
    </tbody>
</table>
</div>

<%@ include file="/WEB-INF/pie.jsp" %>
