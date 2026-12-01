package pe.edu.clinica.web;

/** Utilidades mínimas para construir JSON sin dependencias externas. */
public final class Json {

    private Json() { }

    public static String esc(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "")
                .replace("\t", " ");
    }

    public static String str(String s) {
        return "\"" + esc(s) + "\"";
    }
}
