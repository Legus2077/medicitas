<%@ page pageEncoding="UTF-8"  contentType="text/html; charset=UTF-8" import="java.util.*, pe.edu.clinica.modelo.Especialidad" %>
<% String ctx = request.getContextPath(); %>
<%@ include file="/WEB-INF/cabecera.jsp" %>

<% String error = (String) request.getAttribute("error");
   if (error != null) { %>
    <div class="alert alert-danger"><%= error %></div>
<% } %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h2 class="h4 mb-0">Especialidades</h2>
    <a class="btn btn-success" href="<%= ctx %>/especialidades?accion=nuevo">Nueva especialidad</a>
</div>

<div class="table-responsive">
<table class="table table-bordered table-hover bg-white align-middle">
    <thead class="table-light">
    <tr><th>ID</th><th>Nombre</th><th>Descripción</th><th style="width:170px">Acciones</th></tr>
    </thead>
    <tbody>
    <%
        List<Especialidad> lista = (List<Especialidad>) request.getAttribute("lista");
        if (lista == null) lista = Collections.emptyList();
        for (Especialidad esp : lista) {
    %>
    <tr>
        <td><%= esp.getId() %></td>
        <td><%= esp.getNombre() %></td>
        <td><%= esp.getDescripcion() == null ? "" : esp.getDescripcion() %></td>
        <td>
            <a class="btn btn-sm btn-outline-primary" href="<%= ctx %>/especialidades?accion=editar&id=<%= esp.getId() %>">Editar</a>
            <a class="btn btn-sm btn-outline-danger" href="<%= ctx %>/especialidades?accion=eliminar&id=<%= esp.getId() %>"
               onclick="return confirm('¿Eliminar esta especialidad?')">Eliminar</a>
        </td>
    </tr>
    <% } %>
    </tbody>
</table>
</div>

<%@ include file="/WEB-INF/pie.jsp" %>
