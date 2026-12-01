<%@ page pageEncoding="UTF-8"  contentType="text/html; charset=UTF-8" import="java.util.*, pe.edu.clinica.modelo.Medico" %>
<% String ctx = request.getContextPath(); %>
<%@ include file="/WEB-INF/cabecera.jsp" %>

<%
    List<Medico> medicos = (List<Medico>) request.getAttribute("medicos");
    if (medicos == null) medicos = Collections.emptyList();
%>

<h2 class="h4">Agenda y consultas AJAX</h2>
<p class="text-muted">Las dos consultas se ejecutan sin recargar la página (jQuery + JSON).</p>

<div class="row g-4">
    <!-- Consulta AJAX 1 -->
    <div class="col-lg-6">
        <div class="card h-100">
            <div class="card-header bg-white"><strong>1. Horarios disponibles</strong></div>
            <div class="card-body">
                <div class="row g-2 align-items-end">
                    <div class="col-7">
                        <label class="form-label">Médico</label>
                        <select id="medico" class="form-select">
                            <option value="">-- Seleccione --</option>
                            <% for (Medico m : medicos) { %>
                                <option value="<%= m.getId() %>"><%= m.getNombres() %> - <%= m.getEspecialidadNombre() %></option>
                            <% } %>
                        </select>
                    </div>
                    <div class="col-5">
                        <label class="form-label">Fecha</label>
                        <input type="date" id="fecha" class="form-control" value="<%= java.time.LocalDate.now() %>">
                    </div>
                </div>
                <button class="btn btn-primary mt-3" onclick="cargarHorarios()">Ver horarios</button>
                <hr>
                <div id="horarios" class="d-flex flex-wrap gap-1">
                    <span class="text-muted">Seleccione médico y fecha.</span>
                </div>
            </div>
        </div>
    </div>

    <!-- Consulta AJAX 2 -->
    <div class="col-lg-6">
        <div class="card h-100">
            <div class="card-header bg-white"><strong>2. Buscar citas</strong></div>
            <div class="card-body">
                <div class="row g-2 align-items-end">
                    <div class="col-7">
                        <label class="form-label">Paciente, DNI o médico</label>
                        <input type="text" id="texto" class="form-control" placeholder="Ej. José o 70123456">
                    </div>
                    <div class="col-5">
                        <label class="form-label">Estado</label>
                        <select id="estado" class="form-select">
                            <option value="">Todos</option>
                            <option>PROGRAMADA</option>
                            <option>CONFIRMADA</option>
                            <option>ATENDIDA</option>
                            <option>CANCELADA</option>
                        </select>
                    </div>
                </div>
                <button class="btn btn-primary mt-3" onclick="buscarCitas()">Buscar</button>
                <div class="table-responsive mt-3" style="max-height:260px;overflow:auto">
                    <table class="table table-sm table-bordered mb-0">
                        <thead class="table-light">
                        <tr><th>ID</th><th>Paciente</th><th>Médico</th><th>Fecha</th><th>Hora</th><th>Estado</th></tr>
                        </thead>
                        <tbody id="resultados">
                        <tr><td colspan="6" class="text-center text-muted">Sin búsqueda todavía.</td></tr>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</div>

<script src="<%= ctx %>/vendor/jquery.min.js"></script>
<script>
    var CTX = '<%= ctx %>';

    function cargarHorarios() {
        var medicoId = $('#medico').val();
        var fecha = $('#fecha').val();
        if (!medicoId || !fecha) {
            $('#horarios').html('<span class="text-muted">Seleccione médico y fecha.</span>');
            return;
        }
        $('#horarios').html('<span class="text-muted">Consultando...</span>');
        $.getJSON(CTX + '/api/horarios', { medicoId: medicoId, fecha: fecha })
            .done(function (data) {
                if (!data.length) {
                    $('#horarios').html('<span class="text-danger">No hay horarios libres ese día.</span>');
                    return;
                }
                var html = '';
                data.forEach(function (hora) {
                    var url = CTX + '/citas?accion=nuevo&medicoId=' + medicoId + '&fecha=' + fecha + '&hora=' + hora;
                    html += '<a class="btn btn-sm btn-outline-primary" href="' + url + '">' + hora + '</a>';
                });
                $('#horarios').html(html);
            })
            .fail(function () {
                $('#horarios').html('<span class="text-danger">Error al consultar horarios.</span>');
            });
    }

    function buscarCitas() {
        $.getJSON(CTX + '/api/buscar', { texto: $('#texto').val(), estado: $('#estado').val() })
            .done(function (data) {
                if (!data.length) {
                    $('#resultados').html('<tr><td colspan="6" class="text-center text-muted">Sin resultados.</td></tr>');
                    return;
                }
                var html = '';
                data.forEach(function (c) {
                    html += '<tr><td>' + c.id + '</td><td>' + c.paciente + '</td><td>' + c.medico +
                            '</td><td>' + c.fecha + '</td><td>' + c.hora + '</td><td>' + c.estado + '</td></tr>';
                });
                $('#resultados').html(html);
            })
            .fail(function () {
                $('#resultados').html('<tr><td colspan="6" class="text-danger">Error en la consulta.</td></tr>');
            });
    }
</script>

<%@ include file="/WEB-INF/pie.jsp" %>
