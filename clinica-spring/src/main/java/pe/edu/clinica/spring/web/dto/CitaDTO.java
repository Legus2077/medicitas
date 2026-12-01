package pe.edu.clinica.spring.web.dto;

import pe.edu.clinica.spring.modelo.Cita;

/** Representación plana de una cita para la API REST que consumirá Angular. */
public record CitaDTO(
        Integer id,
        Integer pacienteId,
        String paciente,
        Integer medicoId,
        String medico,
        String fecha,
        String hora,
        String estado,
        String motivo
) {
    public static CitaDTO de(Cita c) {
        return new CitaDTO(
                c.getId(),
                c.getPaciente().getId(),
                c.getPaciente().getNombres(),
                c.getMedico().getId(),
                c.getMedico().getNombres(),
                c.getFecha().toString(),
                c.getHoraCorta(),
                c.getEstado().name(),
                c.getMotivo());
    }
}
