/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import java.util.Collection;
import java.util.Objects;
import Model.RobotRescate;
import Model.TipoRobot;

/**
Clase utilitaria que proporciona operaciones sobre colecciones de
robots de rescate.
Incluye métodos para mostrar robots por consola y cargar robots
de prueba en una colección.
La clase no puede instanciarse, ya que todos sus métodos son
estáticos.**/
public class ServicioRobots {
    private static final int ID_INICIAL_PRUEBA = 100;
    
    private ServicioRobots() {
    }
    
/**
Muestra por consola todos los robots contenidos en una colección.
La colección puede contener objetos de {@link RobotRescate}
o de cualquier subclase.
@param robots colección de robots a mostrar.
@throws NullPointerException si la colección es nula.*/
    public static void mostrarRobots(Collection<? extends RobotRescate> robots) {

        Objects.requireNonNull(robots, "La colección de robots no puede ser nula.");
        for (RobotRescate robot : robots) {
            System.out.println(robot);
        }
    }
    
/** 
Agrega un conjunto de robots de prueba a la colección indicada.
La colección puede aceptar objetos {@link RobotRescate} o de
cualquiera de sus superclases.
@param robots colección donde se agregarán los robots.
@throws NullPointerException si la colección es nula.*/
public static void cargarRobotsDePrueba(Collection<? super RobotRescate> robots) {
        Objects.requireNonNull(robots, "La colección de robots no puede ser nula.");

        RobotRescate[] robotsDemo = {

                new RobotRescate(ID_INICIAL_PRUEBA,"RX-Alpha","OpenAI Robotics", 200, TipoRobot.EXPLORADOR),

                new RobotRescate(ID_INICIAL_PRUEBA + 1, "Medic-X", "Health Robotics", 180, TipoRobot.MEDICO),

                new RobotRescate(ID_INICIAL_PRUEBA + 2, "Cargo Heavy","Boston Dynamics",300, TipoRobot.CARGA)
        };

        for (RobotRescate robot : robotsDemo) {
            robots.add(robot);
        }

    }

}

