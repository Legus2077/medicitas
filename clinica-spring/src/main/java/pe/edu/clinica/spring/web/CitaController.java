package pe.edu.clinica.spring.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pe.edu.clinica.spring.modelo.Cita;
import pe.edu.clinica.spring.modelo.EstadoCita;
import pe.edu.clinica.spring.servicio.CitaService;
import pe.edu.clinica.spring.servicio.MedicoService;
import pe.edu.clinica.spring.servicio.PacienteService;

import java.time.LocalDate;
import java.time.LocalTime;

@Controller
public class CitaController {

    private final CitaService service;
    private final PacienteService pacienteService;
    private final MedicoService medicoService;

    public CitaController(CitaService service,
                          PacienteService pacienteService,
                          MedicoService medicoService) {
        this.service = service;
        this.pacienteService = pacienteService;
        this.medicoService = medicoService;
    }

    private void combos(Model model) {
        model.addAttribute("pacientes", pacienteService.listar());
        model.addAttribute("medicos", medicoService.listar());
    }

    @GetMapping("/citas")
    public String lista(Model model) {
        model.addAttribute("lista", service.listar());
        return "citas/lista";
    }

    @GetMapping("/citas/nuevo")
    public String nuevo(@RequestParam(required = false) Integer medicoId,
                        @RequestParam(required = false) String fecha,
                        @RequestParam(required = false) String hora,
                        Model model) {
        Cita cita = new Cita();
        if (medicoId != null) {
            cita.setMedico(medicoService.buscar(medicoId));
        }
        if (fecha != null && !fecha.isBlank()) {
            cita.setFecha(LocalDate.parse(fecha));
        }
        if (hora != null && !hora.isBlank()) {
            cita.setHora(LocalTime.parse(hora));
        }
        cita.setEstado(EstadoCita.PROGRAMADA);
        model.addAttribute("registro", cita);
        combos(model);
        return "citas/form";
    }

    @GetMapping("/citas/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        Cita entidad = service.buscar(id);
        model.addAttribute("registro", entidad == null ? new Cita() : entidad);
        combos(model);
        return "citas/form";
    }

    @PostMapping("/citas/guardar")
    public String guardar(@RequestParam(defaultValue = "0") Integer id,
                          @RequestParam Integer pacienteId,
                          @RequestParam Integer medicoId,
                          @RequestParam String fecha,
                          @RequestParam String hora,
                          @RequestParam(required = false) String estado,
                          @RequestParam(required = false) String motivo,
                          Model model) {
        Cita cita = new Cita();
        cita.setId(id);
        cita.setPaciente(pacienteService.buscar(pacienteId));
        cita.setMedico(medicoService.buscar(medicoId));
        cita.setMotivo(motivo);
        try {
            cita.setFecha(LocalDate.parse(fecha));
            cita.setHora(LocalTime.parse(hora));
            cita.setEstado(estado == null || estado.isBlank()
                    ? EstadoCita.PROGRAMADA : EstadoCita.valueOf(estado));
            service.guardar(cita);
            return "redirect:/citas";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("registro", cita);
            combos(model);
            return "citas/form";
        }
    }

    @GetMapping("/citas/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return "redirect:/citas";
    }
}
