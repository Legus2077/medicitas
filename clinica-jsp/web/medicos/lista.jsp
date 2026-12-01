<%@ page pageEncoding="UTF-8"  contentType="text/html; charset=UTF-8" import="java.util.*, pe.edu.clinica.modelo.Medico" %>
<% String ctx = request.getContextPath(); %>
<%@ include file="/WEB-INF/cabecera.jsp" %>

<% String error = (String) request.getAttribute("error");
   if (error != null) { %>
    <div class="alert alert-danger"><%= error %></div>
<% } %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h2 class="h4 mb-0">Médicos</h2>
    <a class="btn btn-success" href="<%= ctx %>/medicos?accion=nuevo">Nuevo médico</a>
</div>

<div class="table-responsive">
<table class="table table-bordered table-hover bg-white align-middle">
    <thead class="table-light">
    <tr><th>ID</th><th>Nombres</th><th>CMP</th><th>Especialidad</th><th style="width:170px">Acciones</th></tr>
    </thead>
    <tbody>
    <%
        List<Medico> lista = (List<Medico>) request.getAttribute("lista");
        if (lista == null) lista = Collections.emptyList();
        for (Medico m : lista) {
    %>
    <tr>
        <td><%= m.getId() %></td>
        <td><%= m.getNombres() %></td>
        <td><%= m.getCmp() %></td>
        <td><%= m.getEspecialidadNombre() %></td>
        <td>
            <a class="btn btn-sm btn-outline-primary" href="<%= ctx %>/medicos?accion=editar&id=<%= m.getId() %>">Editar</a>
            <a class="btn btn-sm btn-outline-danger" href="<%= ctx %>/medicos?accion=eliminar&id=<%= m.getId() %>"
               onclick="return confirm('¿Eliminar este médico?')">Eliminar</a>
        </td>
    </tr>
    <% } %>
    </tbody>
</table>
</div>

<%@ include file="/WEB-INF/pie.jsp" %>
