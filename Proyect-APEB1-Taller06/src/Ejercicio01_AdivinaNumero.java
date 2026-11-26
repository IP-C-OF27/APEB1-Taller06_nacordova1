import java.util.Scanner;
import java.util.Random;
/**
 * Ejercicio 01:Adivina un número: Dada la dinámica de juego computacional,
 * programar una solución que genere un número entero aleatorio entre 1-N, y 
 * solicite al usuario lo adivine; dé pistas si es que el usuario falla, 
 * advirtiendo la cantidad de intentos restantes. Si es que no logra adivinar,
 * muestre el mensaje "GAME OVER".
 * @author Nicolás Córdova
 * @version 1.0
 */
public class Ejercicio01_AdivinaNumero {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        Random ale = new Random();
        int numAle = ale.nextInt(21);
        int numAdv = 0 , intentos = 1;
        System.out.print("Pienso en Num (0-20) , adivina!: ");
        while(intentos <= 3 ){
            intentos++;
            numAdv = tcl.nextInt();
            if(numAdv == numAle)
            {
                System.out.println("BIEN , ADIVINIDASTE");
                break;
             }   
            else
                if(numAle > numAdv)
                    System.out.println("MAL, ES MAYOR!!! ");
                else
                    System.out.println("MAL , ES MENOR!!! ");
             
        }
        if(numAdv != numAle)
            System.out.println("GAME OVER");
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Pienso en Num (0-20) , adivina!: 15
MAL, ES MAYOR!!! 
16
MAL, ES MAYOR!!! 
18
MAL , ES MENOR!!! 
GAME OVER
BUILD SUCCESSFUL (total time: 7 seconds)

 */