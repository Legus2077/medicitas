package pe.edu.clinica.web;

import pe.edu.clinica.dao.CrudDAO;
import pe.edu.clinica.dao.PacienteDAO;
import pe.edu.clinica.modelo.Paciente;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/pacientes")
public class PacienteServlet extends HttpServlet {

    private final CrudDAO<Paciente> dao = new PacienteDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String accion = req.getParameter("accion");
        try {
            if ("nuevo".equals(accion) || "editar".equals(accion)) {
                Paciente p = "editar".equals(accion)
                        ? dao.buscar(Integer.parseInt(req.getParameter("id")))
                        : new Paciente();
                req.setAttribute("registro", p);
                req.getRequestDispatcher("/pacientes/form.jsp").forward(req, resp);
                return;
            }
            if ("eliminar".equals(accion)) {
                dao.eliminar(Integer.parseInt(req.getParameter("id")));
                resp.sendRedirect(req.getContextPath() + "/pacientes");
                return;
            }
            listar(req, resp);
        } catch (SQLException e) {
            req.setAttribute("error", "No se pudo eliminar: el paciente tiene citas registradas.");
            listar(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Paciente p = new Paciente();
        p.setId(parseInt(req.getParameter("id")));
        p.setDni(req.getParameter("dni"));
        p.setNombres(req.getParameter("nombres"));
        p.setTelefono(req.getParameter("telefono"));
        p.setCorreo(req.getParameter("correo"));
        try {
            if (p.getNombres() == null || p.getNombres().trim().isEmpty()) {
                throw new IllegalArgumentException("Los nombres son obligatorios.");
            }
            if (p.getDni() == null || !p.getDni().matches("\\d{8}")) {
                throw new IllegalArgumentException("El DNI debe tener 8 dígitos.");
            }
            dao.guardar(p);
            resp.sendRedirect(req.getContextPath() + "/pacientes");
        } catch (Exception ex) {
            req.setAttribute("error", ex.getMessage());
            req.setAttribute("registro", p);
            req.getRequestDispatcher("/pacientes/form.jsp").forward(req, resp);
        }
    }

    private void listar(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            req.setAttribute("lista", dao.listar());
        } catch (SQLException e) {
            req.setAttribute("error", "Error de base de datos: " + e.getMessage());
        }
        req.getRequestDispatcher("/pacientes/lista.jsp").forward(req, resp);
    }

    private int parseInt(String valor) {
        try { return Integer.parseInt(valor); } catch (Exception e) { return 0; }
    }
}
