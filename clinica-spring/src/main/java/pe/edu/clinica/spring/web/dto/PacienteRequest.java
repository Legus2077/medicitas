package pe.edu.clinica.spring.web.dto;

/** Cuerpo JSON para crear o actualizar un paciente desde Angular. */
public record PacienteRequest(
        Integer id,
        String dni,
        String nombres,
        String telefono,
        String correo
) {
}