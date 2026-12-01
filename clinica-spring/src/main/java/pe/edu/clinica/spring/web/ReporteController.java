package pe.edu.clinica.spring.web;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import pe.edu.clinica.spring.reporte.ReporteExporter;
import pe.edu.clinica.spring.servicio.CitaService;

import java.util.Map;

/** Descarga de reportes: /reportes/citas/pdf y /reportes/citas/excel */
@Controller
public class ReporteController {

    private final CitaService citaService;
    private final Map<String, ReporteExporter> exportadores;

    public ReporteController(CitaService citaService, Map<String, ReporteExporter> exportadores) {
        this.citaService = citaService;
        this.exportadores = exportadores;
    }

    @GetMapping("/reportes/citas/{formato}")
    public ResponseEntity<byte[]> descargar(@PathVariable String formato) {
        ReporteExporter exporter = exportadores.get(formato);
        if (exporter == null) {
            return ResponseEntity.notFound().build();
        }
        byte[] archivo = exporter.exportar(citaService.listar());
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + exporter.getNombreArchivo() + "\"")
                .contentType(MediaType.parseMediaType(exporter.getContentType()))
                .body(archivo);
    }
}
