/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package App;

import Config.AppConfig;
import Model.RobotRescate;
import Model.TipoRobot;
import Service.CentroRescate;
import Service.ServicioRobots;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GestionRobotsRescate {

  public static void main(String[] args) {
        try {
            CentroRescate<RobotRescate> centro = new CentroRescate<>();
            centro.agregar(new RobotRescate(1, "RX-Terra", "Boston Dynamics", 140, TipoRobot.TERRESTRE));
            centro.agregar(new RobotRescate(2, "MediBot Pro", "RescueTech", 180, TipoRobot.MEDICO));
            centro.agregar(new RobotRescate(3, "SkyScan RX", "AeroSafe", 100, TipoRobot.AEREO));
            centro.agregar(new RobotRescate(4, "DeepRescue", "Oceanic Labs", 160, TipoRobot.ACUATICO));
            centro.agregar(new RobotRescate(5, "CargoMax", "Boston Dynamics", 120, TipoRobot.CARGA));
            centro.agregar(new RobotRescate(6, "Explorer Mini", "RescueTech", 80, TipoRobot.EXPLORADOR));
            System.out.println("ROBOTS CARGADOS:");
            centro.paraCadaElemento(robot -> System.out.println(robot));
            System.out.println("\nROBOTS DE TIPO MEDICO:");
            centro.filtrar(robot ->  robot.getTipo() == TipoRobot.MEDICO).forEach(System.out::println);
            System.out.println("\nROBOTS CON AUTONOMÍA MAYOR O IGUAL A 120 MINUTOS:");
            centro.filtrar(robot -> robot.getAutonomiaMinutos() >= 120).forEach(System.out::println);
            System.out.println("\nROBOTS CUYO MODELO CONTIENE 'RX':");
            centro.filtrar(robot -> robot.getModelo().contains("RX")).forEach(System.out::println);
            System.out.println("\nROBOTS ORDENADOS POR ID:");
            centro.ordenar();
            centro.paraCadaElemento(System.out::println);
            System.out.println("\nROBOTS ORDENADOS POR MODELO:");
            centro.ordenar();
            centro.ordenar(Comparator.comparing(RobotRescate::getModelo));
            System.out.println("\nROBOTS ORDENADOS POR AUTONOMÍA DE MAYOR A MENOR:");
            centro.ordenar(Comparator.comparingInt(RobotRescate::getAutonomiaMinutos).reversed());
            System.out.println("\nROBOTS ORDENADOS POR FABRICANTE Y, EN CASO DE EMPATE,POR AUTONOMÍA:");
            centro.ordenar(Comparator.comparing(RobotRescate::getFabricante).thenComparingInt(RobotRescate::getAutonomiaMinutos));
            centro.paraCadaElemento(System.out::println);
            centro.guardarEnArchivo(AppConfig.ARCHIVO_BINARIO);
            CentroRescate<RobotRescate> centroCargadoBinario = new CentroRescate<>();
            centroCargadoBinario.cargarDesdeArchivo(AppConfig.ARCHIVO_BINARIO);
            System.out.println("\nROBOTS CARGADOS DESDE ARCHIVO BINARIO:");
            centroCargadoBinario.paraCadaElemento(System.out::println);
            centro.guardarEnCSV(AppConfig.ARCHIVO_CSV, RobotRescate.getCSVHeader());
            CentroRescate<RobotRescate> centroCargadoCSV = new CentroRescate<>();
            centroCargadoCSV.cargarDesdeCSV(AppConfig.ARCHIVO_CSV,RobotRescate::fromCSV);
            System.out.println("\nROBOTS CARGADOS DESDE ARCHIVO CSV:");
           centroCargadoCSV.paraCadaElemento(System.out::println);
            centro.exportarTXT(AppConfig.ARCHIVO_TXT, AppConfig.TITULO_REPORTE);
            System.out.println("\nMOSTRAR ROBOTS USANDO SERVICIO:");
            List<? extends RobotRescate> robotsParaMostrar = centro.obtenerTodos();
            ServicioRobots.mostrarRobots(robotsParaMostrar);
            System.out.println("\nCARGAR ROBOTS DE PRUEBA USANDO SERVICIO:");
            List<RobotRescate> robotsDemo = new ArrayList<>();
            ServicioRobots.cargarRobotsDePrueba(robotsDemo);
            for (RobotRescate robot : robotsDemo) {
                centro.agregar(robot);
            }
            System.out.println("\nROBOTS LUEGO DE AGREGAR LOS DE PRUEBA:");
            centro.paraCadaElemento(System.out::println);
            List<? super RobotRescate> destinoGenerico = new ArrayList<Object>();
            ServicioRobots.cargarRobotsDePrueba(destinoGenerico);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error de archivo: " + e.getMessage());
        }
    }
}
