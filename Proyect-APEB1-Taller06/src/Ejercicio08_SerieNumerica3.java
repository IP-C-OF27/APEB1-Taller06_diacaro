import java.util.Scanner;
/**
 * Ejercicio 08: "Serie numérica 3: Generar e imprimir la siguiente serie
 * y su sumatoria:
 * sumatoria = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)"
 * @author David Acaro
 * @version 1.0
 */
public class Ejercicio08_SerieNumerica3 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        double sumatoria = 0;
        String serie = "sumatoria = ";
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                sumatoria += 1.0 / i;
                serie += "+(1/" + i + ")";
            } else {
                sumatoria -= 1.0 / i;
                serie += "-(1/" + i + ")";
            }
        }
        System.out.println(serie);
        System.out.println("Resultado: " + sumatoria);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
sumatoria = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)
Resultado: -0.6456349206349207
BUILD SUCCESSFUL (total time: 0 seconds)
 */