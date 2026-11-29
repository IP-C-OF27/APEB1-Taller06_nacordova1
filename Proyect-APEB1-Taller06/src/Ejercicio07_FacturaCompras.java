import java.util.Scanner;
/**
 * Ejercicio 07:Factura de compras: Una empresa de comercialización de 
 * computadoras realiza el proceso de venta haciendo un descuento por tipo de 
 * cliente:

Si es cliente tipo 1 hay un descuento del 10%
Si es cliente tipo 2 hay un descuento del 20%
En caso que sea otro tipo de cliente, no hay descuento.
Generar un proceso que permita ingresar 7 ventas: por cada venta preguntar los 
siguiente datos:
* 
Nombre del cliente
Costo de la computadora (solo se vende una computadora por transacción)
Tipo de cliente
Presentar el siguiente reporte:

Cliente tipo 1, compra computadora con precio $100
 * @author Nicolás Córdova
 * @version 1.0
 */

public class Ejercicio07_FacturaCompras {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre;
        double costo;
        int tipo;
        double descuento;
        double total;
        
        String reporte = "";
        for (int contCiclo = 1; contCiclo <= 7; contCiclo++){
            System.out.println("Venta " + contCiclo);
            System.out.println("Nombre del cliente: ");
            nombre = tcl.nextLine();
            System.out.print("Costo de la computadora: ");
            costo = tcl.nextDouble();
            System.out.print("Tipo de cliente: ");
            tipo = tcl.nextInt();
            tcl.hasNextLine();
            if (tipo == 1) {
                descuento = costo * 0.10;
            }else if(tipo == 2 ){
                descuento = costo * 0.20;
            }else {
                descuento = 0;
            }
            total = costo - descuento;
            reporte = reporte + "Cliente tipo " + tipo + ", compra computadora con precio $" + costo + ", descuento $" + descuento + ", total a pagar $" + total + "\n";              
        }
        System.out.println();
        System.out.println(reporte);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Venta 1
Nombre del cliente: 
Edgar
Costo de la computadora: 800
Tipo de cliente: 2
Venta 2
Nombre del cliente: 
Costo de la computadora: 750
Tipo de cliente: 1
Venta 3
Nombre del cliente: 
Costo de la computadora: 500
Tipo de cliente: 1
Venta 4
Nombre del cliente: 
Costo de la computadora: 200
Tipo de cliente: 1
Venta 5
Nombre del cliente: 
Costo de la computadora: 900
Tipo de cliente: 2
Venta 6
Nombre del cliente: 
Costo de la computadora: 1500
Tipo de cliente: 2
Venta 7
Nombre del cliente: 
Costo de la computadora: 11002
Tipo de cliente: 2

Cliente tipo 2, compra computadora con precio $800.0, descuento $160.0, total a pagar $640.0
Cliente tipo 1, compra computadora con precio $750.0, descuento $75.0, total a pagar $675.0
Cliente tipo 1, compra computadora con precio $500.0, descuento $50.0, total a pagar $450.0
Cliente tipo 1, compra computadora con precio $200.0, descuento $20.0, total a pagar $180.0
Cliente tipo 2, compra computadora con precio $900.0, descuento $180.0, total a pagar $720.0
Cliente tipo 2, compra computadora con precio $1500.0, descuento $300.0, total a pagar $1200.0
Cliente tipo 2, compra computadora con precio $11002.0, descuento $2200.4, total a pagar $8801.6

BUILD SUCCESSFUL (total time: 1 minute 5 seconds)
 */
