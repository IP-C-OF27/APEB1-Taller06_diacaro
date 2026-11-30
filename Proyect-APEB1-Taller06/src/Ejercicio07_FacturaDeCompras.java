import java.util.Scanner;
/**
 * Ejercicio 07: "Factura de compras: Una empresa de comercialización de
 * computadoras realiza el proceso de venta haciendo un descuento por tipo de
 * cliente:
 * Si es cliente tipo 1 hay un descuento del 10%
 * Si es cliente tipo 2 hay un descuento del 20%
 * En caso que sea otro tipo de cliente, no hay descuento.
 * Generar un proceso que permita ingresar 7 ventas: por cada venta preguntar
 * los siguiente datos:
 * Nombre del cliente
 * Costo de la computadora (solo se vende una computadora por transacción)
 * Tipo de cliente
 * Presentar el siguiente reporte:
 * Cliente tipo 1, compra computadora con precio $100"
 * @author David Acaro
 * @version 1.0
 */
public class Ejercicio07_FacturaDeCompras {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre, reporte = "";
        double costo, descuento, total;
        int tipo, cont = 1;
        while (cont <= 7) {
            System.out.println("Nombre del cliente: ");
            nombre = tcl.nextLine();
            System.out.println("Costo de la computadora: ");
            costo = tcl.nextDouble();
            System.out.println("Tipo de cliente: ");
            tipo = tcl.nextInt();
            tcl.nextLine();
            if (tipo == 1)
                descuento = costo * 0.10;
            else
                if (tipo == 2)
                    descuento = costo * 0.20;
                else
                    descuento = 0;
            total = costo - descuento;
            reporte += nombre + ", cliente tipo " + tipo +
                    ", compra computadora con precio $"
                    + costo + ", descuento $" + descuento + ", total a pagar $"
                    + total + "\n";
            cont++;
        }
        System.out.println(reporte);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Nombre del cliente: 
Maria
Costo de la computadora: 
100
Tipo de cliente: 
1
Nombre del cliente: 
Jose
Costo de la computadora: 
500
Tipo de cliente: 
2
Nombre del cliente: 
Anita
Costo de la computadora: 
800
Tipo de cliente: 
3
Nombre del cliente: 
Biche
Costo de la computadora: 
1200
Tipo de cliente: 
1
Nombre del cliente: 
Carla
Costo de la computadora: 
350
Tipo de cliente: 
2
Nombre del cliente: 
Jorge
Costo de la computadora: 
600
Tipo de cliente: 
1
Nombre del cliente: 
Sofia
Costo de la computadora: 
900
Tipo de cliente: 
4
Maria, cliente tipo 1, compra computadora con precio $100.0, descuento $10.0, total a pagar $90.0
Jose, cliente tipo 2, compra computadora con precio $500.0, descuento $100.0, total a pagar $400.0
Anita, cliente tipo 3, compra computadora con precio $800.0, descuento $0.0, total a pagar $800.0
Biche, cliente tipo 1, compra computadora con precio $1200.0, descuento $120.0, total a pagar $1080.0
Carla, cliente tipo 2, compra computadora con precio $350.0, descuento $70.0, total a pagar $280.0
Jorge, cliente tipo 1, compra computadora con precio $600.0, descuento $60.0, total a pagar $540.0
Sofia, cliente tipo 4, compra computadora con precio $900.0, descuento $0.0, total a pagar $900.0
BUILD SUCCESSFUL (total time: 2 minutes 26 seconds)
 */