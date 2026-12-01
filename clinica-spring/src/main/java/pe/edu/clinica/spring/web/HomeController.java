package pe.edu.clinica.spring.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import pe.edu.clinica.spring.servicio.*;

@Controller
public class HomeController {

    private final EspecialidadService especialidadService;
    private final MedicoService medicoService;
    private final PacienteService pacienteService;
    private final CitaService citaService;

    public HomeController(EspecialidadService especialidadService,
                          MedicoService medicoService,
                          PacienteService pacienteService,
                          CitaService citaService) {
        this.especialidadService = especialidadService;
        this.medicoService = medicoService;
        this.pacienteService = pacienteService;
        this.citaService = citaService;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("totalEspecialidades", especialidadService.listar().size());
        model.addAttribute("totalMedicos", medicoService.listar().size());
        model.addAttribute("totalPacientes", pacienteService.listar().size());
        model.addAttribute("totalCitas", citaService.listar().size());
        model.addAttribute("ultimasCitas", citaService.listar().stream().limit(5).toList());
        return "index";
    }
}
