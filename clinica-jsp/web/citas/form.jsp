<%@ page pageEncoding="UTF-8"  contentType="text/html; charset=UTF-8" import="java.util.*, pe.edu.clinica.modelo.*" %>
<% String ctx = request.getContextPath(); %>
<%@ include file="/WEB-INF/cabecera.jsp" %>

<%
    Cita r = (Cita) request.getAttribute("registro");
    if (r == null) r = new Cita();
    List<Paciente> pacientes = (List<Paciente>) request.getAttribute("pacientes");
    if (pacientes == null) pacientes = Collections.emptyList();
    List<Medico> medicos = (List<Medico>) request.getAttribute("medicos");
    if (medicos == null) medicos = Collections.emptyList();
    String error = (String) request.getAttribute("error");
    if (error != null) {
%>
    <div class="alert alert-danger"><%= error %></div>
<% } %>

<h2 class="h4"><%= r.getId() == 0 ? "Nueva cita" : "Editar cita" %></h2>

<form method="post" action="<%= ctx %>/citas" class="card p-4 bg-white" style="max-width:700px">
    <input type="hidden" name="id" value="<%= r.getId() %>">
    <div class="row">
        <div class="col-md-6 mb-3">
            <label class="form-label">Paciente *</label>
            <select name="pacienteId" class="form-select" required>
                <option value="">-- Seleccione --</option>
                <% for (Paciente p : pacientes) { %>
                    <option value="<%= p.getId() %>" <%= p.getId() == r.getPacienteId() ? "selected" : "" %>>
                        <%= p.getNombres() %> (<%= p.getDni() %>)
                    </option>
                <% } %>
            </select>
        </div>
        <div class="col-md-6 mb-3">
            <label class="form-label">Médico *</label>
            <select name="medicoId" class="form-select" required>
                <option value="">-- Seleccione --</option>
                <% for (Medico m : medicos) { %>
                    <option value="<%= m.getId() %>" <%= m.getId() == r.getMedicoId() ? "selected" : "" %>>
                        <%= m.getNombres() %> - <%= m.getEspecialidadNombre() %>
                    </option>
                <% } %>
            </select>
        </div>
        <div class="col-md-4 mb-3">
            <label class="form-label">Fecha *</label>
            <input type="date" name="fecha" class="form-control" required
                   value="<%= r.getFecha() == null ? "" : r.getFecha() %>">
        </div>
        <div class="col-md-4 mb-3">
            <label class="form-label">Hora *</label>
            <input type="time" name="hora" class="form-control" required
                   value="<%= r.getHoraCorta() == null ? "" : r.getHoraCorta() %>">
        </div>
        <div class="col-md-4 mb-3">
            <label class="form-label">Estado</label>
            <select name="estado" class="form-select">
                <% String[] estados = {"PROGRAMADA", "CONFIRMADA", "ATENDIDA", "CANCELADA"};
                   for (String est : estados) { %>
                    <option value="<%= est %>" <%= est.equals(r.getEstado()) ? "selected" : "" %>><%= est %></option>
                <% } %>
            </select>
        </div>
    </div>
    <div class="mb-3">
        <label class="form-label">Motivo</label>
        <textarea name="motivo" class="form-control" rows="2" maxlength="150"><%= r.getMotivo() == null ? "" : r.getMotivo() %></textarea>
    </div>
    <div>
        <button class="btn btn-primary" type="submit">Guardar</button>
        <a class="btn btn-secondary" href="<%= ctx %>/citas">Cancelar</a>
    </div>
</form>

<%@ include file="/WEB-INF/pie.jsp" %>
