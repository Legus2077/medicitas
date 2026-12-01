package pe.edu.clinica.spring.reporte;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Component;
import pe.edu.clinica.spring.modelo.Cita;

import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/** Genera el reporte de citas en PDF con OpenPDF. */
@Component("pdf")
public class PdfReporteExporter implements ReporteExporter {

    @Override
    public byte[] exportar(List<Cita> citas) {
        try (ByteArrayOutputStream salida = new ByteArrayOutputStream()) {
            Document documento = new Document(PageSize.A4.rotate(), 24, 24, 24, 24);
            PdfWriter.getInstance(documento, salida);
            documento.open();

            Font titulo = new Font(Font.HELVETICA, 16, Font.BOLD);
            Font cabecera = new Font(Font.HELVETICA, 10, Font.BOLD);
            documento.add(new Paragraph("Reporte de citas - Clinica", titulo));
            documento.add(new Paragraph("Generado: " +
                    LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))));
            documento.add(Chunk.NEWLINE);

            PdfPTable tabla = new PdfPTable(new float[]{5, 18, 18, 13, 9, 15});
            tabla.setWidthPercentage(100);
            for (String h : new String[]{"ID", "Paciente", "Medico", "Fecha", "Hora", "Estado"}) {
                PdfPCell celda = new PdfPCell(new Phrase(h, cabecera));
                celda.setGrayFill(0.90f);
                tabla.addCell(celda);
            }
            for (Cita c : citas) {
                tabla.addCell(String.valueOf(c.getId()));
                tabla.addCell(c.getPaciente().getNombres());
                tabla.addCell(c.getMedico().getNombres());
                tabla.addCell(c.getFecha().toString());
                tabla.addCell(c.getHoraCorta());
                tabla.addCell(c.getEstado().name());
            }
            documento.add(tabla);
            documento.close();
            return salida.toByteArray();
        } catch (Exception e) {
            throw new IllegalStateException("No se pudo generar el PDF", e);
        }
    }

    @Override
    public String getContentType() {
        return "application/pdf";
    }

    @Override
    public String getNombreArchivo() {
        return "reporte-citas.pdf";
    }
}
