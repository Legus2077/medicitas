package pe.edu.clinica.web;

import pe.edu.clinica.dao.CrudDAO;
import pe.edu.clinica.dao.EspecialidadDAO;
import pe.edu.clinica.modelo.Especialidad;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/especialidades")
public class EspecialidadServlet extends HttpServlet {

    private final CrudDAO<Especialidad> dao = new EspecialidadDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String accion = req.getParameter("accion");
        try {
            if ("nuevo".equals(accion)) {
                req.setAttribute("registro", new Especialidad());
                req.getRequestDispatcher("/especialidades/form.jsp").forward(req, resp);
                return;
            }
            if ("editar".equals(accion)) {
                req.setAttribute("registro", dao.buscar(Integer.parseInt(req.getParameter("id"))));
                req.getRequestDispatcher("/especialidades/form.jsp").forward(req, resp);
                return;
            }
            if ("eliminar".equals(accion)) {
                dao.eliminar(Integer.parseInt(req.getParameter("id")));
                resp.sendRedirect(req.getContextPath() + "/especialidades");
                return;
            }
            listar(req, resp);
        } catch (SQLException e) {
            req.setAttribute("error", "No se pudo eliminar: la especialidad tiene médicos asociados.");
            listar(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Especialidad e = new Especialidad();
        e.setId(parseInt(req.getParameter("id")));
        e.setNombre(req.getParameter("nombre"));
        e.setDescripcion(req.getParameter("descripcion"));
        try {
            if (e.getNombre() == null || e.getNombre().trim().isEmpty()) {
                throw new IllegalArgumentException("El nombre es obligatorio.");
            }
            dao.guardar(e);
            resp.sendRedirect(req.getContextPath() + "/especialidades");
        } catch (Exception ex) {
            req.setAttribute("error", ex.getMessage());
            req.setAttribute("registro", e);
            req.getRequestDispatcher("/especialidades/form.jsp").forward(req, resp);
        }
    }

    private void listar(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            req.setAttribute("lista", dao.listar());
        } catch (SQLException e) {
            req.setAttribute("error", "Error de base de datos: " + e.getMessage());
        }
        req.getRequestDispatcher("/especialidades/lista.jsp").forward(req, resp);
    }

    private int parseInt(String valor) {
        try { return Integer.parseInt(valor); } catch (Exception e) { return 0; }
    }
}
