package pe.edu.clinica.spring.web;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import pe.edu.clinica.spring.modelo.Paciente;
import pe.edu.clinica.spring.servicio.PacienteService;

@Controller
public class PacienteController {

    private final PacienteService service;

    public PacienteController(PacienteService service) {
        this.service = service;
    }

    @GetMapping("/pacientes")
    public String lista(Model model) {
        model.addAttribute("lista", service.listar());
        return "pacientes/lista";
    }

    @GetMapping("/pacientes/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("registro", new Paciente());
        return "pacientes/form";
    }

    @GetMapping("/pacientes/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        Paciente entidad = service.buscar(id);
        model.addAttribute("registro", entidad == null ? new Paciente() : entidad);
        return "pacientes/form";
    }

    @PostMapping("/pacientes/guardar")
    public String guardar(@RequestParam(defaultValue = "0") Integer id,
                          @RequestParam String dni,
                          @RequestParam String nombres,
                          @RequestParam(required = false) String telefono,
                          @RequestParam(required = false) String correo,
                          Model model) {
        Paciente entidad = new Paciente();
        entidad.setId(id);
        entidad.setDni(dni);
        entidad.setNombres(nombres);
        entidad.setTelefono(telefono);
        entidad.setCorreo(correo);

        if (nombres == null || nombres.isBlank()) {
            model.addAttribute("error", "Los nombres son obligatorios.");
            model.addAttribute("registro", entidad);
            return "pacientes/form";
        }
        if (dni == null || !dni.matches("\\d{8}")) {
            model.addAttribute("error", "El DNI debe tener 8 dígitos.");
            model.addAttribute("registro", entidad);
            return "pacientes/form";
        }
        service.guardar(entidad);
        return "redirect:/pacientes";
    }

    @GetMapping("/pacientes/eliminar/{id}")
    public String eliminar(@PathVariable Integer id, RedirectAttributes flash) {
        try {
            service.eliminar(id);
        } catch (DataIntegrityViolationException e) {
            flash.addFlashAttribute("error", "No se puede eliminar: tiene citas registradas.");
        }
        return "redirect:/pacientes";
    }
}
