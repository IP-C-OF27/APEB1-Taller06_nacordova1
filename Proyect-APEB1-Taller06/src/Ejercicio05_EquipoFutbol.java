import java.util.Scanner;
/**
 * Ejercicio 05:Equipo de futbol: Generar una solución que permita ingresar 
 * jugadores de fútbol; por cada jugador se debe solicitar:

Nombre el jugador
Posición en el campo de juego
Edad
Estatura
El ciclo de ingreso de información deberá terminar cuando el usuario lo decida. 
Se debe imprimir el siguiente reporte (usar una cadena de acumulación):
Listado de Jugadores
1. Alexander Dominguez -Arquero-, edad 32, estatura 1.95
2. Xavier Arreaga -Defensa-, edad 24, estatura 1.85
3. Moisés Caicedo -Mediocentro-, edad 19, estatura 1.88
4. Ángel Mena -Delantero-, edad 32, estatura 1.75
5. Michael Estrada -Delantero-, edad 27, estatura 1.93
Promedio de edades:  26.8
Promedio de estaturas: 1.87
 * @author Nicolás Córdova
 * @version 1.0
 */

public class Ejercicio05_EquipoFutbol{
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre;
        String posicion;
        int edad;
        double estatura;
        int contCiclo = 0;
        int sumaEdades = 0;
        double sumaEstaturas = 0;
        int opcion = 1;
        String reporte = "Listado de jugadores\n";
        while (opcion == 1) {
            System.out.print("Nombre: ");
            nombre = tcl.nextLine();
            System.out.print("Posicion: ");
            posicion = tcl.nextLine();
            System.out.print("Edad: ");
            edad = tcl.nextInt();
            System.out.print("Estatura: ");
            estatura = tcl.nextDouble();
            contCiclo = contCiclo + 1;
            sumaEdades = sumaEdades + edad;
            sumaEstaturas = sumaEstaturas + estatura;
            reporte = reporte + contCiclo + "." + nombre + " -" + posicion + "-, edad" + edad + ", estatura " + estatura + "\n";
            System.out.print("Desea ingresar otro jugador? (1 = si, 0 = no");
            opcion = tcl.nextInt();
            tcl.nextLine();
        }
        double promedioEdades = (double) sumaEdades / contCiclo;
        double promedioEstaturas = sumaEstaturas / contCiclo;
        System.out.println("");
        System.out.println(reporte);
        System.out.println("Promedio de edades: " + promedioEdades);
        System.out.println("Promedio de estaturas: " + promedioEstaturas); 
     }
}         
   
/***
 * EVIDENCIA DEL RUN:
 * run:
Nombre: Leo Messi
Posicion: Delantero
Edad: 38
Estatura: 170
Desea ingresar otro jugador? (1 = si, 0 = no0

Listado de jugadores
1.Leo Messi -Delantero-, edad38, estatura 170.0

Promedio de edades: 38.0
Promedio de estaturas: 170.0
BUILD SUCCESSFUL (total time: 17 seconds)
 */
