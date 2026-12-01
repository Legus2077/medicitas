package pe.edu.clinica.spring.servicio;

import org.springframework.stereotype.Service;
import pe.edu.clinica.spring.modelo.Cita;
import pe.edu.clinica.spring.modelo.EstadoCita;
import pe.edu.clinica.spring.repositorio.CitaRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

@Service
public class CitaServiceImpl implements CitaService {

    private final CitaRepository repositorio;

    public CitaServiceImpl(CitaRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<Cita> listar() {
        return repositorio.findAllByOrderByFechaDescHoraAsc();
    }

    @Override
    public Cita buscar(Integer id) {
        return repositorio.findById(id).orElse(null);
    }

    @Override
    public Cita guardar(Cita cita) {
        if (cita.getId() != null) {
            Cita actual = repositorio.findById(cita.getId()).orElse(null);
            if (actual != null) {
                validarTransicionEstado(actual.getEstado(), cita.getEstado());
            }
        }

        if (cita.getMedico() != null && cita.getFecha() != null && cita.getHora() != null) {
            List<Cita> choques = repositorio.findByMedico_IdAndFechaAndHora(
                    cita.getMedico().getId(), cita.getFecha(), cita.getHora());
            for (Cita otra : choques) {
                boolean vigente = otra.getEstado() != EstadoCita.CANCELADA;
                boolean esOtraFila = !Objects.equals(otra.getId(), cita.getId());
                if (vigente && esOtraFila) {
                    throw new IllegalStateException(
                            "Ese médico ya tiene una cita en esa fecha y hora.");
                }
            }
        }
        return repositorio.save(cita);
    }

    private void validarTransicionEstado(EstadoCita actual, EstadoCita nuevo) {
        if (nuevo == null || actual == null || actual == nuevo) return;
        if (actual == EstadoCita.CANCELADA) {
            throw new IllegalStateException("Una cita cancelada no puede cambiar de estado.");
        }
        if (actual == EstadoCita.ATENDIDA && nuevo != EstadoCita.ATENDIDA) {
            throw new IllegalStateException("Una cita atendida no puede volver a un estado anterior.");
        }
        if (actual == EstadoCita.PROGRAMADA
                && !(nuevo == EstadoCita.CONFIRMADA || nuevo == EstadoCita.CANCELADA)) {
            throw new IllegalStateException("Una cita programada solo puede confirmarse o cancelarse.");
        }
        if (actual == EstadoCita.CONFIRMADA
                && !(nuevo == EstadoCita.ATENDIDA || nuevo == EstadoCita.CANCELADA)) {
            throw new IllegalStateException("Una cita confirmada solo puede atenderse o cancelarse.");
        }
    }

    @Override
    public void eliminar(Integer id) {
        repositorio.deleteById(id);
    }

    @Override
    public List<Cita> buscar(String texto, EstadoCita estado) {
        String filtro = texto == null ? "" : texto.trim().toLowerCase(Locale.ROOT);
        List<Cita> resultado = new ArrayList<>();
        for (Cita c : listar()) {
            boolean coincideTexto = filtro.isEmpty()
                    || c.getPaciente().getNombres().toLowerCase(Locale.ROOT).contains(filtro)
                    || c.getPaciente().getDni().contains(filtro)
                    || c.getMedico().getNombres().toLowerCase(Locale.ROOT).contains(filtro);
            boolean coincideEstado = estado == null || c.getEstado() == estado;
            if (coincideTexto && coincideEstado) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    @Override
    public List<String> horariosLibres(Integer medicoId, LocalDate fecha) {
        List<Cita> ocupadas = repositorio.findByMedico_IdAndFecha(medicoId, fecha);
        List<String> libres = new ArrayList<>();
        for (int minuto = 8 * 60; minuto < 17 * 60; minuto += 30) {
            String hora = String.format("%02d:%02d", minuto / 60, minuto % 60);
            boolean ocupada = ocupadas.stream()
                    .filter(c -> c.getEstado() != EstadoCita.CANCELADA)
                    .anyMatch(c -> c.getHoraCorta().equals(hora));
            if (!ocupada) {
                libres.add(hora);
            }
        }
        return libres;
    }
}
