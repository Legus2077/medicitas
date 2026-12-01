package pe.edu.clinica.web;

import pe.edu.clinica.dao.CitaDAO;
import pe.edu.clinica.dao.MedicoDAO;
import pe.edu.clinica.dao.PacienteDAO;
import pe.edu.clinica.modelo.Cita;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/citas")
public class CitaServlet extends HttpServlet {

    private final CitaDAO citaDAO = new CitaDAO();
    private final PacienteDAO pacienteDAO = new PacienteDAO();
    private final MedicoDAO medicoDAO = new MedicoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String accion = req.getParameter("accion");
        try {
            if ("nuevo".equals(accion) || "editar".equals(accion)) {
                Cita c;
                if ("editar".equals(accion)) {
                    c = citaDAO.buscar(Integer.parseInt(req.getParameter("id")));
                } else {
                    c = new Cita();
                    c.setMedicoId(parseInt(req.getParameter("medicoId")));
                    c.setFecha(req.getParameter("fecha"));
                    c.setHora(req.getParameter("hora"));
                    c.setEstado("PROGRAMADA");
                }
                req.setAttribute("registro", c);
                cargarCombos(req);
                req.getRequestDispatcher("/citas/form.jsp").forward(req, resp);
                return;
            }
            if ("agenda".equals(accion)) {
                req.setAttribute("medicos", medicoDAO.listar());
                req.getRequestDispatcher("/citas/agenda.jsp").forward(req, resp);
                return;
            }
            if ("eliminar".equals(accion)) {
                citaDAO.eliminar(Integer.parseInt(req.getParameter("id")));
                resp.sendRedirect(req.getContextPath() + "/citas");
                return;
            }
            listar(req, resp);
        } catch (SQLException e) {
            req.setAttribute("error", "Error de base de datos: " + e.getMessage());
            listar(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Cita c = new Cita();
        c.setId(parseInt(req.getParameter("id")));
        c.setPacienteId(parseInt(req.getParameter("pacienteId")));
        c.setMedicoId(parseInt(req.getParameter("medicoId")));
        c.setFecha(req.getParameter("fecha"));
        c.setHora(req.getParameter("hora"));
        c.setEstado(req.getParameter("estado"));
        c.setMotivo(req.getParameter("motivo"));

        try {
            if (c.getPacienteId() == 0) {
                throw new IllegalArgumentException("Debe seleccionar un paciente.");
            }
            if (c.getMedicoId() == 0) {
                throw new IllegalArgumentException("Debe seleccionar un médico.");
            }
            if (c.getFecha() == null || c.getFecha().isEmpty() || c.getHora() == null || c.getHora().isEmpty()) {
                throw new IllegalArgumentException("La fecha y la hora son obligatorias.");
            }
            if (c.getEstado() == null || c.getEstado().isEmpty()) {
                c.setEstado("PROGRAMADA");
            }
            citaDAO.guardar(c);
            resp.sendRedirect(req.getContextPath() + "/citas");
        } catch (Exception ex) {
            req.setAttribute("error", ex.getMessage());
            req.setAttribute("registro", c);
            try {
                cargarCombos(req);
            } catch (SQLException ignore) { }
            req.getRequestDispatcher("/citas/form.jsp").forward(req, resp);
        }
    }

    private void listar(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            req.setAttribute("lista", citaDAO.listar());
        } catch (SQLException e) {
            req.setAttribute("error", "Error de base de datos: " + e.getMessage());
        }
        req.getRequestDispatcher("/citas/lista.jsp").forward(req, resp);
    }

    private void cargarCombos(HttpServletRequest req) throws SQLException {
        req.setAttribute("pacientes", pacienteDAO.listar());
        req.setAttribute("medicos", medicoDAO.listar());
    }

    private int parseInt(String valor) {
        try { return Integer.parseInt(valor); } catch (Exception e) { return 0; }
    }
}
