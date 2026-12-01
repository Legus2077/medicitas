<%@ page pageEncoding="UTF-8"  contentType="text/html; charset=UTF-8" import="pe.edu.clinica.modelo.Paciente" %>
<% String ctx = request.getContextPath(); %>
<%@ include file="/WEB-INF/cabecera.jsp" %>

<% Paciente r = (Paciente) request.getAttribute("registro");
   if (r == null) r = new Paciente();
   String error = (String) request.getAttribute("error");
   if (error != null) { %>
    <div class="alert alert-danger"><%= error %></div>
<% } %>

<h2 class="h4"><%= r.getId() == 0 ? "Nuevo paciente" : "Editar paciente" %></h2>

<form method="post" action="<%= ctx %>/pacientes" class="card p-4 bg-white" style="max-width:600px">
    <input type="hidden" name="id" value="<%= r.getId() %>">
    <div class="mb-3">
        <label class="form-label">DNI * (8 dígitos)</label>
        <input type="text" name="dni" class="form-control" required pattern="\d{8}" maxlength="8"
               value="<%= r.getDni() == null ? "" : r.getDni() %>">
    </div>
    <div class="mb-3">
        <label class="form-label">Nombres *</label>
        <input type="text" name="nombres" class="form-control" required maxlength="100"
               value="<%= r.getNombres() == null ? "" : r.getNombres() %>">
    </div>
    <div class="mb-3">
        <label class="form-label">Teléfono</label>
        <input type="text" name="telefono" class="form-control" maxlength="15"
               value="<%= r.getTelefono() == null ? "" : r.getTelefono() %>">
    </div>
    <div class="mb-3">
        <label class="form-label">Correo</label>
        <input type="email" name="correo" class="form-control" maxlength="100"
               value="<%= r.getCorreo() == null ? "" : r.getCorreo() %>">
    </div>
    <div>
        <button class="btn btn-primary" type="submit">Guardar</button>
        <a class="btn btn-secondary" href="<%= ctx %>/pacientes">Cancelar</a>
    </div>
</form>

<%@ include file="/WEB-INF/pie.jsp" %>
