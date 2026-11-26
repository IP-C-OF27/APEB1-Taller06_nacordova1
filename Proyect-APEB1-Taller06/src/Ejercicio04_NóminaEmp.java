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
        String nombre;
        int diasTrabajados;
        double costoDía;
        double cantidadCancelar;
        for(int contCiclo = 1; contCiclo <= 5; contCiclo++){
            System.out.print("Nombre del empleado" + contCiclo + ":");
            nombre = tcl.nextLine();
            System.out.print("Dias trabajados: ");
            diasTrabajados = tcl.nextInt();
            System.out.print("Costo del dia: $");
            costoDía = tcl.nextDouble();
            cantidadCancelar = diasTrabajados*costoDía;
            System.out.println("NOMBRE: " + nombre);
            System.out.println("NUMERO DE DÍAS TRABAJADOS: " + diasTrabajados);
            System.out.println("COSTO DEL DÍA: $" + costoDía);
            System.out.println("CANTIDAD A CANCELAR: $" + cantidadCancelar);
            System.out.println("-----------------------------");
            
        }
    }
}
/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */
