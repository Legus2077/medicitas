package pe.edu.clinica.web;

import pe.edu.clinica.dao.CitaDAO;
import pe.edu.clinica.modelo.Cita;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Endpoints AJAX del sistema:
 *   GET /api/horarios?medicoId=1&fecha=2026-12-01
 *   GET /api/buscar?texto=jose&estado=PROGRAMADA
 */
@WebServlet("/api/*")
public class ApiServlet extends HttpServlet {

    private final CitaDAO citaDAO = new CitaDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        String ruta = req.getPathInfo() == null ? "" : req.getPathInfo();

        try {
            if ("/horarios".equals(ruta)) {
                horarios(req, resp, out);
            } else if ("/buscar".equals(ruta)) {
                buscar(req, out);
            } else {
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                out.print("{\"error\":\"Ruta no encontrada\"}");
            }
        } catch (Exception e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\":" + Json.str(e.getMessage()) + "}");
        }
    }

    /** Consulta AJAX 1: calcula los cupos libres de un médico en una fecha. */
    private void horarios(HttpServletRequest req, HttpServletResponse resp, PrintWriter out)
            throws Exception {
        int medicoId = parseInt(req.getParameter("medicoId"));
        String fecha = req.getParameter("fecha");
        if (medicoId == 0 || fecha == null || fecha.isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.print("{\"error\":\"medicoId y fecha son obligatorios\"}");
            return;
        }

        Set<String> ocupadas = new HashSet<>(citaDAO.horasOcupadas(medicoId, fecha));
        List<String> libres = new ArrayList<>();
        for (int minuto = 8 * 60; minuto < 17 * 60; minuto += 30) {
            String hora = String.format("%02d:%02d", minuto / 60, minuto % 60);
            if (!ocupadas.contains(hora)) {
                libres.add(hora);
            }
        }

        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < libres.size(); i++) {
            if (i > 0) json.append(',');
            json.append(Json.str(libres.get(i)));
        }
        out.print(json.append(']'));
    }

    /** Consulta AJAX 2: búsqueda de citas por paciente/DNI/médico y estado. */
    private void buscar(HttpServletRequest req, PrintWriter out) throws Exception {
        String texto = req.getParameter("texto");
        String estado = req.getParameter("estado");
        List<Cita> citas = citaDAO.buscarFiltro(texto, estado);

        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < citas.size(); i++) {
            Cita c = citas.get(i);
            if (i > 0) json.append(',');
            json.append('{')
                .append("\"id\":").append(c.getId()).append(',')
                .append("\"paciente\":").append(Json.str(c.getPacienteNombre())).append(',')
                .append("\"medico\":").append(Json.str(c.getMedicoNombre())).append(',')
                .append("\"fecha\":").append(Json.str(c.getFecha())).append(',')
                .append("\"hora\":").append(Json.str(c.getHoraCorta())).append(',')
                .append("\"estado\":").append(Json.str(c.getEstado())).append(',')
                .append("\"motivo\":").append(Json.str(c.getMotivo()))
                .append('}');
        }
        out.print(json.append(']'));
    }

    private int parseInt(String valor) {
        try { return Integer.parseInt(valor); } catch (Exception e) { return 0; }
    }
}
