import java.util.Scanner;
/**
 * Ejercicio 04:Nómina empresa: Realizar un programa Java que permita pedir por 
 * teclado el nombre de 5 empleados. Por cada empleado se debe solicitar el 
 * nombre, numero de días trabajados y costo del día trabajo. 
 * Calcular el valor a cancelar por la empresa para cada empleado. 
 * Presentar un reporte como el siguiente:
 * NOMBRE	NUMERO DE DÍAS TRABAJADOS	COSTO DEL DÍA	CANTIDAD A CANCELAR
Nombre 1	           10		             $2.5               $25   
Nombre 2	           11	                     $2	                $22                       
Nombre 3	           9	                     $3	                $27
Nombre 4	           5	                     $4	                $20
Nombre 5	           12	                     $2	                $24
 * 
 * @author Nicolás Córdova
 * @version 1.0
 */

public class Ejercicio04_NóminaEmp {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombres;
        int dias;
        double costos;
        double pagos; 
        String reporte = "NOMBRE\tDIAS TRABAJADOS\tCOSTO DEL DIA\tCANTIDAD A CANCELAR\n";
        for (int contCiclo = 1; contCiclo <= 5; contCiclo++){
            System.out.println("Empleado " + contCiclo);
            System.out.print("Nombre: ");
            nombres = tcl.nextLine();
            System.out.print("Dias Trabajados: ");
            dias = tcl.nextInt();
            System.out.print("Costo del dia: ");
            costos = tcl.nextDouble();
            tcl.nextLine();
            pagos = dias * costos;
            reporte = reporte + nombres + "\t" + dias + "\t\t$" + costos + "\t\t$" + pagos + "\n";
        }
        System.out.println("");
        System.out.println(reporte);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Empleado 1
Nombre: Niko
Dias Trabajados: 5
Costo del dia: 10
Empleado 2
Nombre: Mateo
Dias Trabajados: 4
Costo del dia: 10
Empleado 3
Nombre: Julio
Dias Trabajados: 3
Costo del dia: 10
Empleado 4
Nombre: Zambo
Dias Trabajados: 5
Costo del dia: 10
Empleado 5
Nombre: Lola
Dias Trabajados: 4
Costo del dia: 10

NOMBRE	DIAS TRABAJADOS	COSTO DEL DIA	CANTIDAD A CANCELAR
Niko	5		$10.0		$50.0
Mateo	4		$10.0		$40.0
Julio	3		$10.0		$30.0
Zambo	5		$10.0		$50.0
Lola	4		$10.0		$40.0

BUILD SUCCESSFUL (total time: 39 seconds)
 */
