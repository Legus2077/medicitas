package pe.edu.clinica.web;

import pe.edu.clinica.dao.CrudDAO;
import pe.edu.clinica.dao.EspecialidadDAO;
import pe.edu.clinica.dao.MedicoDAO;
import pe.edu.clinica.modelo.Medico;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/medicos")
public class MedicoServlet extends HttpServlet {

    private final CrudDAO<Medico> dao = new MedicoDAO();
    private final EspecialidadDAO especialidadDAO = new EspecialidadDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String accion = req.getParameter("accion");
        try {
            if ("nuevo".equals(accion) || "editar".equals(accion)) {
                Medico m = "editar".equals(accion)
                        ? dao.buscar(Integer.parseInt(req.getParameter("id")))
                        : new Medico();
                req.setAttribute("registro", m);
                req.setAttribute("especialidades", especialidadDAO.listar());
                req.getRequestDispatcher("/medicos/form.jsp").forward(req, resp);
                return;
            }
            if ("eliminar".equals(accion)) {
                dao.eliminar(Integer.parseInt(req.getParameter("id")));
                resp.sendRedirect(req.getContextPath() + "/medicos");
                return;
            }
            listar(req, resp);
        } catch (SQLException e) {
            req.setAttribute("error", "No se pudo eliminar: el médico tiene citas registradas.");
            listar(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Medico m = new Medico();
        m.setId(parseInt(req.getParameter("id")));
        m.setNombres(req.getParameter("nombres"));
        m.setCmp(req.getParameter("cmp"));
        m.setEspecialidadId(parseInt(req.getParameter("especialidadId")));
        try {
            if (m.getNombres() == null || m.getNombres().trim().isEmpty()) {
                throw new IllegalArgumentException("Los nombres son obligatorios.");
            }
            if (m.getEspecialidadId() == 0) {
                throw new IllegalArgumentException("Debe seleccionar una especialidad.");
            }
            dao.guardar(m);
            resp.sendRedirect(req.getContextPath() + "/medicos");
        } catch (Exception ex) {
            req.setAttribute("error", ex.getMessage());
            req.setAttribute("registro", m);
            try {
                req.setAttribute("especialidades", especialidadDAO.listar());
            } catch (SQLException ignore) { }
            req.getRequestDispatcher("/medicos/form.jsp").forward(req, resp);
        }
    }

    private void listar(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            req.setAttribute("lista", dao.listar());
        } catch (SQLException e) {
            req.setAttribute("error", "Error de base de datos: " + e.getMessage());
        }
        req.getRequestDispatcher("/medicos/lista.jsp").forward(req, resp);
    }

    private int parseInt(String valor) {
        try { return Integer.parseInt(valor); } catch (Exception e) { return 0; }
    }
}
