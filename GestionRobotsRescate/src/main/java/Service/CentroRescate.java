package Service;

import Model.RobotRescate;
import Persistence.CSVSerializable;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;


/** Representa un centro de rescate encargado de administrar una colección de robots de rescate.
Proporciona operaciones para agregar, eliminar, obtener, ordenar, filtrar y recorrer los elementos almacenados, además de permitir la
persistencia de la información mediante archivos binarios, CSV y TXT.
La clase utiliza genéricos para trabajar con cualquier tipo que
implemente {@link Comparable} y {@link CSVSerializable}, garantizando
el orden natural de los elementos y su exportación/importación en
formato CSV *
@param <T> tipo de elemento administrado por el centro. **/
public class CentroRescate<T extends CSVSerializable & Serializable & Comparable<? super T>>  implements Serializable {
    private static final long serialVersionUID = 1L;
    
/**Colección que almacena los elementos administrados por el centro.*/
    private List<T> elementos;

public CentroRescate() {
    elementos = new ArrayList<>();
}

public void agregar(T elemento) {

    if (elemento == null) {
        throw new IllegalArgumentException("No se puede agregar un elemento nulo.");
    }

    elementos.add(elemento);
}
public T obtener(int indice) {

    validarIndice(indice);

    return elementos.get(indice);
}
public void eliminar(int indice) {

    validarIndice(indice);

    elementos.remove(indice);
}

private void validarIndice(int indice) {

    if (indice < 0 || indice >= elementos.size()) {throw new IndexOutOfBoundsException("Índice fuera de rango.");
    }
}

public List<T> obtenerTodos() {
    return new ArrayList<>(elementos);
}

/**
Obtiene todos los elementos que cumplen un criterio determinado.*
@param criterio condición utilizada para filtrar los elementos.*
@return lista con los elementos que cumplen el criterio.*
@throws NullPointerException si el criterio es nulo.*/
public List<T> filtrar(Predicate<? super T> criterio) {
    Objects.requireNonNull(criterio, "El criterio no puede ser nulo.");
    List<T> resultado = new ArrayList<>();

    for (T elemento : elementos) {
        if (criterio.test(elemento)) {
            resultado.add(elemento);
        }
    }

    return resultado;
}


/**
Ejecuta una acción sobre cada elemento almacenado.*
@param accion acción a ejecutar para cada elemento.*
@throws NullPointerException si la acción es nula.*/
public void paraCadaElemento(Consumer<? super T> accion) {
    for (T elemento : elementos) {
        accion.accept(elemento);
    }

}

public void ordenar() {
    elementos.sort(null);
}

/**
Ordena los elementos utilizando el comparador indicado.
@param comparador criterio de ordenamiento.
@throws NullPointerException si el comparador es nulo.*/
public void ordenar(Comparator<? super T> comparador) {
    elementos.sort(comparador);
}

/**
Guarda el centro de rescate completo en un archivo binario mediante
serialización.
@param ruta ruta del archivo destino.
@throws IOException si ocurre un error durante la escritura.*/
public void guardarEnArchivo(String ruta) throws IOException {

    Objects.requireNonNull(ruta, "La ruta no puede ser nula.");

    crearCarpetasSiNoExisten(ruta);

    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ruta))) {
        oos.writeObject(this);
    }
}

/**
Recupera el contenido del centro desde un archivo binario.*
@param ruta ruta del archivo origen.*
@throws IOException si ocurre un error de lectura.
@throws ClassNotFoundException si el contenido del archivo no puede
convertirse al tipo esperado.*/
public void cargarDesdeArchivo(String ruta)
        throws IOException, ClassNotFoundException {

    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ruta))) {

        CentroRescate<T> centro = (CentroRescate<T>) ois.readObject();

        this.elementos = centro.elementos;

    }
}

/**
Exporta los elementos del centro a un archivo CSV.
@param ruta ruta del archivo destino.
@param encabezado primera línea del archivo CSV.
@throws IOException si ocurre un error durante la escritura.*/
public void guardarEnCSV(String ruta, String encabezado) throws IOException {
    Objects.requireNonNull(ruta);
    Objects.requireNonNull(encabezado);
    crearCarpetasSiNoExisten(ruta);
    
    try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
         bw.write(encabezado);
         bw.newLine();

        for (T elemento : elementos) {
            bw.write(elemento.toCSV());
            bw.newLine();
        }
    }
}

/**
Carga elementos desde un archivo CSV utilizando una función que
transforma cada línea en un objeto.
@param ruta ruta del archivo CSV.
@param mapeador función encargada de convertir cada línea del archivo
en un objeto del tipo correspondiente.
@throws IOException si ocurre un error durante la lectura.*/
public void cargarDesdeCSV(String ruta, Function<String, T> mapeador) throws IOException {
    elementos.clear();

    try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
        br.readLine();
        String linea;

        while ((linea = br.readLine()) != null) {
            elementos.add(mapeador.apply(linea));
        }

    }
}

/**
Genera un reporte en formato TXT con los elementos almacenados.
@param ruta ruta del archivo destino.
@param titulo título del reporte.
@throws IOException si ocurre un error durante la escritura.*/
public void exportarTXT(String ruta, String titulo) throws IOException {
    Objects.requireNonNull(ruta);
    Objects.requireNonNull(titulo);
    crearCarpetasSiNoExisten(ruta);
    
    try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {

        bw.write(titulo);
        bw.newLine();
        bw.write("----------------------------");
        bw.newLine();
        bw.newLine();

        for (T elemento : elementos) {

            if (elemento instanceof RobotRescate robot) {

                bw.write("ID: " + robot.getId());
                bw.newLine();

                bw.write("Modelo: " + robot.getModelo());
                bw.newLine();

                bw.write("Fabricante: " + robot.getFabricante());
                bw.newLine();

                bw.write("Autonomía: "
                        + robot.getAutonomiaMinutos()
                        + " minutos");
                bw.newLine();

                bw.write("Tipo: " + robot.getTipo());
                bw.newLine();
                bw.newLine();
            }
        }
    }
}

/**
Crea automáticamente las carpetas necesarias para la ruta indicada,
en caso de que no existan.
@param ruta ruta del archivo que se desea crear.
@throws IOException si no es posible crear las carpetas.*/
private void crearCarpetasSiNoExisten(String ruta) {

    File archivo = new File(ruta);

    File carpeta = archivo.getParentFile();

    if (carpeta != null && !carpeta.exists()) {
        carpeta.mkdirs();
    }

}

}