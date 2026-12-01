package pe.edu.clinica.spring.web;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.clinica.spring.modelo.*;
import pe.edu.clinica.spring.servicio.*;
import pe.edu.clinica.spring.web.dto.CitaDTO;
import pe.edu.clinica.spring.web.dto.CitaRequest;
import pe.edu.clinica.spring.web.dto.PacienteRequest;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

/**
 * API REST que consumirá la aplicación Angular.
 * Evidencia de la integración Angular - Spring Boot por HTTP.
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = {"http://localhost:4200", "http://127.0.0.1:4200", "http://localhost"})
public class ApiController {

    private final CitaService citaService;
    private final MedicoService medicoService;
    private final PacienteService pacienteService;
    private final EspecialidadService especialidadService;

    public ApiController(CitaService citaService,
                         MedicoService medicoService,
                         PacienteService pacienteService,
                         EspecialidadService especialidadService) {
        this.citaService = citaService;
        this.medicoService = medicoService;
        this.pacienteService = pacienteService;
        this.especialidadService = especialidadService;
    }

    @GetMapping("/citas")
    public List<CitaDTO> citas(@RequestParam(required = false) String texto,
                               @RequestParam(required = false) EstadoCita estado) {
        return citaService.buscar(texto, estado).stream().map(CitaDTO::de).toList();
    }

    @GetMapping("/citas/{id}")
    public ResponseEntity<CitaDTO> cita(@PathVariable Integer id) {
        Cita c = citaService.buscar(id);
        return c == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(CitaDTO.de(c));
    }

    @PostMapping("/citas")
    public ResponseEntity<?> crear(@RequestBody CitaRequest request) {
        try {
            Cita cita = armarCita(request);
            Cita guardada = citaService.guardar(cita);
            return ResponseEntity.status(HttpStatus.CREATED).body(CitaDTO.de(guardada));
        } catch (IllegalStateException | IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/citas/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody CitaRequest request) {
        try {
            Cita cita = armarCita(request);
            cita.setId(id);
            return ResponseEntity.ok(CitaDTO.de(citaService.guardar(cita)));
        } catch (IllegalStateException | IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/citas/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        citaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/medicos")
    public List<Medico> medicos() {
        return medicoService.listar();
    }

    @GetMapping("/pacientes")
    public List<Paciente> pacientes() {
        return pacienteService.listar();
    }

    @PostMapping("/pacientes")
    public ResponseEntity<?> crearPaciente(@RequestBody PacienteRequest request) {
        try {
            Paciente paciente = armarPaciente(request);
            paciente.setId(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(pacienteService.guardar(paciente));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "El DNI ya está registrado."));
        }
    }

    @PutMapping("/pacientes/{id}")
    public ResponseEntity<?> actualizarPaciente(@PathVariable Integer id, @RequestBody PacienteRequest request) {
        try {
            if (pacienteService.buscar(id) == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Paciente no encontrado."));
            }
            Paciente paciente = armarPaciente(request);
            paciente.setId(id);
            return ResponseEntity.ok(pacienteService.guardar(paciente));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "El DNI ya está registrado."));
        }
    }

    @DeleteMapping("/pacientes/{id}")
    public ResponseEntity<?> eliminarPaciente(@PathVariable Integer id) {
        try {
            pacienteService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "No se puede eliminar el paciente porque tiene citas registradas."));
        }
    }

    @GetMapping("/especialidades")
    public List<Especialidad> especialidades() {
        return especialidadService.listar();
    }

    @GetMapping("/horarios")
    public List<String> horarios(@RequestParam Integer medicoId, @RequestParam String fecha) {
        return citaService.horariosLibres(medicoId, LocalDate.parse(fecha));
    }

    private Cita armarCita(CitaRequest r) {
        if (r.pacienteId() == null || r.medicoId() == null) {
            throw new IllegalArgumentException("Paciente y médico son obligatorios.");
        }
        Paciente paciente = pacienteService.buscar(r.pacienteId());
        Medico medico = medicoService.buscar(r.medicoId());
        if (paciente == null || medico == null) {
            throw new IllegalArgumentException("Paciente o médico no existe.");
        }
        Cita cita = new Cita();
        cita.setPaciente(paciente);
        cita.setMedico(medico);
        cita.setFecha(LocalDate.parse(r.fecha()));
        cita.setHora(LocalTime.parse(r.hora()));
        cita.setEstado(r.estado() == null ? EstadoCita.PROGRAMADA : EstadoCita.valueOf(r.estado()));
        cita.setMotivo(r.motivo());
        return cita;
    }

    private Paciente armarPaciente(PacienteRequest r) {
        if (r.dni() == null || !r.dni().matches("\\d{8}")) {
            throw new IllegalArgumentException("El DNI debe tener 8 dígitos.");
        }
        if (r.nombres() == null || r.nombres().trim().isEmpty()) {
            throw new IllegalArgumentException("Los nombres del paciente son obligatorios.");
        }
        Paciente paciente = new Paciente();
        paciente.setDni(r.dni().trim());
        paciente.setNombres(r.nombres().trim());
        paciente.setTelefono(r.telefono() == null ? null : r.telefono().trim());
        paciente.setCorreo(r.correo() == null ? null : r.correo().trim());
        return paciente;
    }
}
