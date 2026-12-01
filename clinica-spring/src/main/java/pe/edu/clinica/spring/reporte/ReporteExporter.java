package pe.edu.clinica.spring.reporte;

import pe.edu.clinica.spring.modelo.Cita;

import java.util.List;

/**
 * Abstracción de exportación (SOLID: abierto/cerrado).
 * Agregar un nuevo formato no obliga a modificar los controladores.
 */
public interface ReporteExporter {
    byte[] exportar(List<Cita> citas);
    String getContentType();
    String getNombreArchivo();
}
