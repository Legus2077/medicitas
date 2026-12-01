<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% String ctx = request.getContextPath(); %>
<%@ include file="/WEB-INF/cabecera.jsp" %>

<div class="p-4 mb-4 bg-white rounded-3 border">
    <h1 class="h3">Sistema Web de Gestión de Citas</h1>
    <p class="text-muted mb-0">
        Clínica — mantenimientos JSP/Servlet, consultas AJAX y agenda de atención.
    </p>
</div>

<div class="row g-3">
    <div class="col-md-4">
        <div class="card h-100">
            <div class="card-body">
                <h5 class="card-title">Especialidades</h5>
                <p class="card-text text-muted">Registro de las especialidades médicas.</p>
                <a href="<%= ctx %>/especialidades" class="btn btn-outline-primary">Abrir</a>
            </div>
        </div>
    </div>
    <div class="col-md-4">
        <div class="card h-100">
            <div class="card-body">
                <h5 class="card-title">Médicos</h5>
                <p class="card-text text-muted">Profesionales y su especialidad.</p>
                <a href="<%= ctx %>/medicos" class="btn btn-outline-primary">Abrir</a>
            </div>
        </div>
    </div>
    <div class="col-md-4">
        <div class="card h-100">
            <div class="card-body">
                <h5 class="card-title">Pacientes</h5>
                <p class="card-text text-muted">Datos de contacto e identificación.</p>
                <a href="<%= ctx %>/pacientes" class="btn btn-outline-primary">Abrir</a>
            </div>
        </div>
    </div>
    <div class="col-md-6">
        <div class="card h-100">
            <div class="card-body">
                <h5 class="card-title">Citas</h5>
                <p class="card-text text-muted">Programación y control del estado de las citas.</p>
                <a href="<%= ctx %>/citas" class="btn btn-outline-primary">Abrir</a>
            </div>
        </div>
    </div>
    <div class="col-md-6">
        <div class="card h-100 border-success">
            <div class="card-body">
                <h5 class="card-title">Agenda y consultas AJAX</h5>
                <p class="card-text text-muted">Horarios libres y búsqueda de citas sin recargar la página.</p>
                <a href="<%= ctx %>/citas?accion=agenda" class="btn btn-success">Abrir</a>
            </div>
        </div>
    </div>
</div>

<%@ include file="/WEB-INF/pie.jsp" %>
