package pe.edu.clinica.spring.web;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import pe.edu.clinica.spring.modelo.Especialidad;
import pe.edu.clinica.spring.modelo.Medico;
import pe.edu.clinica.spring.servicio.EspecialidadService;
import pe.edu.clinica.spring.servicio.MedicoService;

@Controller
public class MedicoController {

    private final MedicoService service;
    private final EspecialidadService especialidadService;

    public MedicoController(MedicoService service, EspecialidadService especialidadService) {
        this.service = service;
        this.especialidadService = especialidadService;
    }

    private void combos(Model model) {
        model.addAttribute("especialidades", especialidadService.listar());
    }

    @GetMapping("/medicos")
    public String lista(Model model) {
        model.addAttribute("lista", service.listar());
        return "medicos/lista";
    }

    @GetMapping("/medicos/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("registro", new Medico());
        combos(model);
        return "medicos/form";
    }

    @GetMapping("/medicos/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        Medico entidad = service.buscar(id);
        model.addAttribute("registro", entidad == null ? new Medico() : entidad);
        combos(model);
        return "medicos/form";
    }

    @PostMapping("/medicos/guardar")
    public String guardar(@RequestParam(defaultValue = "0") Integer id,
                          @RequestParam String nombres,
                          @RequestParam String cmp,
                          @RequestParam Integer especialidadId,
                          Model model) {
        Medico entidad = new Medico();
        entidad.setId(id);
        entidad.setNombres(nombres);
        entidad.setCmp(cmp);
        Especialidad especialidad = especialidadService.buscar(especialidadId);
        entidad.setEspecialidad(especialidad);

        if (nombres == null || nombres.isBlank() || cmp == null || cmp.isBlank() || especialidad == null) {
            model.addAttribute("error", "Nombres, CMP y especialidad son obligatorios.");
            model.addAttribute("registro", entidad);
            combos(model);
            return "medicos/form";
        }
        service.guardar(entidad);
        return "redirect:/medicos";
    }

    @GetMapping("/medicos/eliminar/{id}")
    public String eliminar(@PathVariable Integer id, RedirectAttributes flash) {
        try {
            service.eliminar(id);
        } catch (DataIntegrityViolationException e) {
            flash.addFlashAttribute("error", "No se puede eliminar: tiene citas registradas.");
        }
        return "redirect:/medicos";
    }
}
