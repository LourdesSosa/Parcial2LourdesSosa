package Config;

/**
Centraliza las constantes de configuración utilizadas por la
aplicación.
Incluye rutas de archivos, títulos de reportes y separadores
empleados durante la importación y exportación de datos.
Al concentrar estos valores en una única clase, se facilita el
mantenimiento del sistema y se evita el uso de literales repetidos
en el código.**/
public final class AppConfig {

    private AppConfig(){}

    public static final String ARCHIVO_BINARIO = "archivos/robots.dat";

    public static final String ARCHIVO_CSV = "archivos/robots.csv";

    public static final String ARCHIVO_TXT = "archivos/reporte.txt";

    public static final String TITULO_REPORTE = "REPORTE DE ROBOTS DE RESCATE";

    public static final String SEPARADOR_CSV = ",";
    
    public static final String CARPETA_ARCHIVOS = "archivos/";
    
    public static final String SEPARADOR_REPORTE = "----------------------------------------";
    
    public static final String CSV_HEADER = "id,modelo,fabricante,autonomiaMinutos,tipo";
}

