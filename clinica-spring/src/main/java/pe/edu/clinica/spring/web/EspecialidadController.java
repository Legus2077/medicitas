package pe.edu.clinica.spring.web;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import pe.edu.clinica.spring.modelo.Especialidad;
import pe.edu.clinica.spring.servicio.EspecialidadService;

@Controller
public class EspecialidadController {

    private final EspecialidadService service;

    public EspecialidadController(EspecialidadService service) {
        this.service = service;
    }

    @GetMapping("/especialidades")
    public String lista(Model model) {
        model.addAttribute("lista", service.listar());
        return "especialidades/lista";
    }

    @GetMapping("/especialidades/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("registro", new Especialidad());
        return "especialidades/form";
    }

    @GetMapping("/especialidades/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        Especialidad entidad = service.buscar(id);
        model.addAttribute("registro", entidad == null ? new Especialidad() : entidad);
        return "especialidades/form";
    }

    @PostMapping("/especialidades/guardar")
    public String guardar(@RequestParam(defaultValue = "0") Integer id,
                          @RequestParam String nombre,
                          @RequestParam(required = false) String descripcion,
                          Model model) {
        Especialidad entidad = new Especialidad();
        entidad.setId(id);
        entidad.setNombre(nombre);
        entidad.setDescripcion(descripcion);
        if (nombre == null || nombre.isBlank()) {
            model.addAttribute("error", "El nombre es obligatorio.");
            model.addAttribute("registro", entidad);
            return "especialidades/form";
        }
        service.guardar(entidad);
        return "redirect:/especialidades";
    }

    @GetMapping("/especialidades/eliminar/{id}")
    public String eliminar(@PathVariable Integer id, RedirectAttributes flash) {
        try {
            service.eliminar(id);
        } catch (DataIntegrityViolationException e) {
            flash.addFlashAttribute("error", "No se puede eliminar: tiene médicos asociados.");
        }
        return "redirect:/especialidades";
    }
}
