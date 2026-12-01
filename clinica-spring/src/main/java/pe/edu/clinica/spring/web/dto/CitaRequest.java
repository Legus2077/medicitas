package pe.edu.clinica.spring.web.dto;

/** Cuerpo JSON para crear o actualizar una cita desde Angular. */
public record CitaRequest(
        Integer id,
        Integer pacienteId,
        Integer medicoId,
        String fecha,
        String hora,
        String estado,
        String motivo
) {
}
