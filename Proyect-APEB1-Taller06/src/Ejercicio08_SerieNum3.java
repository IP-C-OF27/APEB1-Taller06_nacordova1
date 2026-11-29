import java.util.Scanner;
/**
 * Ejercicio 08:Serie numérica 3: Generar e imprimir la siguiente serie y su
 sumatoria:
 sumatoria = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)
 * @author Nicolás Córdova
 * @version 1.0
 */

public class Ejercicio08_SerieNum3 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        double sumatoria = 0;
        double termino;
        int signo = -1;
        String serie = "sumatoria = ";
        for(int contCiclo = 1; contCiclo <= 10; contCiclo++){
            termino = signo * (1.0 / contCiclo);
            sumatoria = sumatoria + termino;
            if (signo == -1){
                serie = serie + "-(1/" + contCiclo + ")";
            }else {
                serie = serie + "+(1/" + contCiclo + ")";
            }
            signo = signo * -1;
        }
        System.out.println(serie);
        System.out.println("Resultado de la sumatoria: " + sumatoria);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
sumatoria = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)
Resultado de la sumatoria: -0.6456349206349207
BUILD SUCCESSFUL (total time: 0 seconds)
 */
