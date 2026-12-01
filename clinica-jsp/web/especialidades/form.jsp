<%@ page pageEncoding="UTF-8"  contentType="text/html; charset=UTF-8" import="pe.edu.clinica.modelo.Especialidad" %>
<% String ctx = request.getContextPath(); %>
<%@ include file="/WEB-INF/cabecera.jsp" %>

<% Especialidad r = (Especialidad) request.getAttribute("registro");
   if (r == null) r = new Especialidad();
   String error = (String) request.getAttribute("error");
   if (error != null) { %>
    <div class="alert alert-danger"><%= error %></div>
<% } %>

<h2 class="h4"><%= r.getId() == 0 ? "Nueva especialidad" : "Editar especialidad" %></h2>

<form method="post" action="<%= ctx %>/especialidades" class="card p-4 bg-white" style="max-width:600px">
    <input type="hidden" name="id" value="<%= r.getId() %>">
    <div class="mb-3">
        <label class="form-label">Nombre *</label>
        <input type="text" name="nombre" class="form-control" required maxlength="80"
               value="<%= r.getNombre() == null ? "" : r.getNombre() %>">
    </div>
    <div class="mb-3">
        <label class="form-label">Descripción</label>
        <input type="text" name="descripcion" class="form-control" maxlength="150"
               value="<%= r.getDescripcion() == null ? "" : r.getDescripcion() %>">
    </div>
    <div>
        <button class="btn btn-primary" type="submit">Guardar</button>
        <a class="btn btn-secondary" href="<%= ctx %>/especialidades">Cancelar</a>
    </div>
</form>

<%@ include file="/WEB-INF/pie.jsp" %>
