import java.util.Scanner;
/**
 * Ejercicio 06:Reporte de notas: Generar un programa Java que permita ingresar
 4 estudiantes; por cada uno de ellos ingresar el nombre del estudiante, el 
 promedio de ciclo. Presentar el siguiente reporte

NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO
Estudiante 1	10	Aprobado
Estudiante 2	6.9	Reprobado
Estudiante 3	7	Aprobado
Estudiante 4	5	Reprobado
Atención: con base al valor del promedio, usted debe asignar en cada registro 
el ESTADO de: Aprobado o Reprobado. (Nota: se reprueba cuando la nota es 
menor a 7 pts.)
 * @author Nicolás Córdova
 * @version 1.0
 */

public class Ejercicio06_ReporteNOtas {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre;
        double promedio;
        String estado;
        String reporte = "NOMBRE\t\tPROMEDIO\t\tESTADO\n";
        for(int contCiclo = 1; contCiclo<= 4; contCiclo++){
            System.out.println("Estudiante: " + contCiclo);
            System.out.print("Nombre: ");
            nombre = tcl.nextLine();
            System.out.print("Promedio: ");
            promedio = tcl.nextDouble();
            tcl.nextLine();
            if (promedio < 7){
                estado = "Repobrado";
            }else {
                estado = "Aprobado";
            }
            reporte = reporte + nombre + "\t\t\t\t" + promedio + "\t\t\t" + estado + "\n";
        }
        System.out.println();
        System.out.println(reporte);
    }
}
/***
 * EVIDENCIA DEL RUN:
run:
Estudiante: 1
Nombre: Niko
Promedio: 7,5
Estudiante: 2
Nombre: Omar
Promedio: 8,3
Estudiante: 3
Nombre: Alfonso
Promedio: 6,7
Estudiante: 4
Nombre: Maria
Promedio: 5

NOMBRE		PROMEDIO		ESTADO
Niko				7.5			Aprobado
Omar				8.3			Aprobado
Alfonso				6.7			Repobrado
Maria				5.0			Repobrado

BUILD SUCCESSFUL (total time: 41 seconds)
 */

