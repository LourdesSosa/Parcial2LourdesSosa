package Model;

import java.io.Serializable;
import java.util.Objects;
import Config.AppConfig;
import Exceptions.RobotInvalidoException;
import Persistence.CSVSerializable;
import Util.Validador;


/**Representa un robot de rescate utilizado en operativos de emergencia.
 Cada robot posee un identificador único, un modelo, un fabricante,
una autonomía expresada en minutos y un tipo que determina su
especialidad
La clase implementa {@link Comparable} para permitir el ordenamiento
natural por identificador, {@link Serializable} para permitir su
serialización y {@link CSVSerializable} para facilitar la exportación
e importación en formato CSV.
**/
public class RobotRescate implements Comparable<RobotRescate>, Serializable, CSVSerializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String modelo;
    private String fabricante;
    private int autonomiaMinutos;
    private TipoRobot tipo;
    
    public RobotRescate(int id, String modelo, String fabricante, int autonomiaMinutos, TipoRobot tipo) throws RobotInvalidoException {
        setId(id);
        setModelo(modelo);
        setFabricante(fabricante);
        setAutonomiaMinutos(autonomiaMinutos);
        setTipo(tipo);
    }
    
    public static String getCSVHeader() {
        return AppConfig.CSV_HEADER;
    }
    
    public int getId() {
        return id;
    }

    public String getModelo() {
        return modelo;
    }

    public String getFabricante() {
        return fabricante;
    }

    public int getAutonomiaMinutos() {
        return autonomiaMinutos;
    }

    public TipoRobot getTipo() {
        return tipo;
    }
    public void setId(int id) throws RobotInvalidoException {

        Validador.validarPositivo(id, "ID");
        this.id = id;
    }

    public void setModelo(String modelo) throws RobotInvalidoException {
        Validador.validarCadena(modelo, "modelo");
        this.modelo = modelo;
    }

    public void setFabricante(String fabricante)  throws RobotInvalidoException {
        Validador.validarCadena(fabricante, "fabricante");
        this.fabricante = fabricante;
    }

    public void setAutonomiaMinutos(int autonomiaMinutos)  throws RobotInvalidoException {
        Validador.validarPositivo(autonomiaMinutos, "autonomía");
        this.autonomiaMinutos = autonomiaMinutos;
    }

    public void setTipo(TipoRobot tipo) throws RobotInvalidoException {
        Validador.validarNoNulo(tipo, "tipo");
        this.tipo = tipo;
    }
    
    @Override
    public int compareTo(RobotRescate otro) {
        return Integer.compare(this.id, otro.id);
    }
    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null)
            return false;

        if (getClass() != obj.getClass())
            return false;

        RobotRescate other = (RobotRescate) obj;

        return id == other.id;
    }
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    @Override
public String toCSV() {

    return id
            + AppConfig.SEPARADOR_CSV
            + modelo
            + AppConfig.SEPARADOR_CSV
            + fabricante
            + AppConfig.SEPARADOR_CSV
            + autonomiaMinutos
            + AppConfig.SEPARADOR_CSV
            + tipo;
}

/**Crea un robot a partir de una línea en formato CSV.
@param linea linea del archivo CSV.
@return robot construido a partir de la línea.
@throws RobotInvalidoException si la línea tiene un formato inválido. **/
public static RobotRescate fromCSV(String linea)  throws RobotInvalidoException {
    
    Validador.validarCadena(linea, "línea CSV");

    String[] datos = linea.split(AppConfig.SEPARADOR_CSV);

    if (datos.length != 5) {
         throw new RobotInvalidoException("Formato CSV inválido.");
    }

    try {

        int id = Integer.parseInt(datos[0].trim());

        String modelo = datos[1].trim();

        String fabricante = datos[2].trim();

        int autonomia = Integer.parseInt(datos[3].trim());

        TipoRobot tipo = TipoRobot.valueOf(datos[4].trim().toUpperCase());

        return new RobotRescate(id, modelo, fabricante, autonomia,  tipo);

    } catch (NumberFormatException e) {throw new RobotInvalidoException( "Error al convertir valores numéricos.");

    } catch (IllegalArgumentException e) {throw new RobotInvalidoException("Tipo de robot inválido.");
    }

}
@Override
public String toString() {

    return "RobotRescate{" +
            "id=" + id +
            ", modelo='" + modelo + '\'' +
            ", fabricante='" + fabricante + '\'' +
            ", autonomiaMinutos=" + autonomiaMinutos +
            ", tipo=" + tipo +
            '}';
}
}



