/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Persistence;

/**Define el comportamiento necesario para convertir
un objeto a una representación en formato CSV, Las clases que implementen esta interfaz podrán exportarse a archivos CSV.
**/
public interface CSVSerializable {
/**
Convierte el objeto a una línea en formato CSV.
@return representación del objeto en formato CSV.
**/
    String toCSV();
}
