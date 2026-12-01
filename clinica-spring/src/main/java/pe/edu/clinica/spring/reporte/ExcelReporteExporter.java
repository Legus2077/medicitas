package pe.edu.clinica.spring.reporte;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;
import pe.edu.clinica.spring.modelo.Cita;

import java.io.ByteArrayOutputStream;
import java.util.List;

/** Genera el reporte de citas en Excel (XLSX) con Apache POI. */
@Component("excel")
public class ExcelReporteExporter implements ReporteExporter {

    @Override
    public byte[] exportar(List<Cita> citas) {
        try (XSSFWorkbook libro = new XSSFWorkbook();
             ByteArrayOutputStream salida = new ByteArrayOutputStream()) {

            Sheet hoja = libro.createSheet("Citas");
            String[] cabeceras = {"ID", "Paciente", "DNI", "Medico", "Especialidad",
                                  "Fecha", "Hora", "Estado", "Motivo"};

            CellStyle estilo = libro.createCellStyle();
            Font fuente = libro.createFont();
            fuente.setBold(true);
            estilo.setFont(fuente);

            Row filaHeader = hoja.createRow(0);
            for (int i = 0; i < cabeceras.length; i++) {
                filaHeader.createCell(i).setCellValue(cabeceras[i]);
                filaHeader.getCell(i).setCellStyle(estilo);
            }

            int filaNum = 1;
            for (Cita c : citas) {
                Row fila = hoja.createRow(filaNum++);
                fila.createCell(0).setCellValue(c.getId());
                fila.createCell(1).setCellValue(c.getPaciente().getNombres());
                fila.createCell(2).setCellValue(c.getPaciente().getDni());
                fila.createCell(3).setCellValue(c.getMedico().getNombres());
                fila.createCell(4).setCellValue(c.getMedico().getEspecialidad().getNombre());
                fila.createCell(5).setCellValue(c.getFecha().toString());
                fila.createCell(6).setCellValue(c.getHoraCorta());
                fila.createCell(7).setCellValue(c.getEstado().name());
                fila.createCell(8).setCellValue(c.getMotivo() == null ? "" : c.getMotivo());
            }

            for (int i = 0; i < cabeceras.length; i++) {
                hoja.autoSizeColumn(i);
            }
            libro.write(salida);
            return salida.toByteArray();
        } catch (Exception e) {
            throw new IllegalStateException("No se pudo generar el Excel", e);
        }
    }

    @Override
    public String getContentType() {
        return "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
    }

    @Override
    public String getNombreArchivo() {
        return "reporte-citas.xlsx";
    }
}
