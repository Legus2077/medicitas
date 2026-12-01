<%@ page pageEncoding="UTF-8"  contentType="text/html; charset=UTF-8" import="java.util.*, pe.edu.clinica.modelo.Medico, pe.edu.clinica.modelo.Especialidad" %>
<% String ctx = request.getContextPath(); %>
<%@ include file="/WEB-INF/cabecera.jsp" %>

<% Medico r = (Medico) request.getAttribute("registro");
   if (r == null) r = new Medico();
   List<Especialidad> especialidades = (List<Especialidad>) request.getAttribute("especialidades");
   if (especialidades == null) especialidades = Collections.emptyList();
   String error = (String) request.getAttribute("error");
   if (error != null) { %>
    <div class="alert alert-danger"><%= error %></div>
<% } %>

<h2 class="h4"><%= r.getId() == 0 ? "Nuevo médico" : "Editar médico" %></h2>

<form method="post" action="<%= ctx %>/medicos" class="card p-4 bg-white" style="max-width:600px">
    <input type="hidden" name="id" value="<%= r.getId() %>">
    <div class="mb-3">
        <label class="form-label">Nombres *</label>
        <input type="text" name="nombres" class="form-control" required maxlength="100"
               value="<%= r.getNombres() == null ? "" : r.getNombres() %>">
    </div>
    <div class="mb-3">
        <label class="form-label">CMP *</label>
        <input type="text" name="cmp" class="form-control" required maxlength="20"
               value="<%= r.getCmp() == null ? "" : r.getCmp() %>">
    </div>
    <div class="mb-3">
        <label class="form-label">Especialidad *</label>
        <select name="especialidadId" class="form-select" required>
            <option value="">-- Seleccione --</option>
            <% for (Especialidad esp : especialidades) { %>
                <option value="<%= esp.getId() %>" <%= esp.getId() == r.getEspecialidadId() ? "selected" : "" %>>
                    <%= esp.getNombre() %>
                </option>
            <% } %>
        </select>
    </div>
    <div>
        <button class="btn btn-primary" type="submit">Guardar</button>
        <a class="btn btn-secondary" href="<%= ctx %>/medicos">Cancelar</a>
    </div>
</form>

<%@ include file="/WEB-INF/pie.jsp" %>
