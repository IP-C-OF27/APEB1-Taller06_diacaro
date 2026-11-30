import java.util.Scanner;
/**
 * Ejercicio 06: "Reporte de notas: Generar un programa Java que permita
 * ingresar 4 estudiantes; por cada uno ingresar el nombre del estudiante,
 * el promedio de ciclo. Presentar el siguiente reporte:
 * NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO
 * Estudiante 1	                10	       Aprobado
 * Estudiante 2	                6.9	       Reprobado
 * Estudiante 3	                7	       Aprobado
 * Estudiante 4	                5	       Reprobado
 * Atención: con base al valor del promedio, usted debe asignar en cada 
 * registro el ESTADO de: Aprobado o Reprobado. (Nota: se reprueba cuando la 
 * nota es menor a 7 pts.)"
 * @author David Acaro
 * @version 1.0
 */
public class Ejercicio06_ReporteDeNotas {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre, estado;
        double promedio;
        String reporte = "NOMBRE DEL ESTUDIANTE\tPROMEDIO\tESTADO\n";
        for (int i = 1; i <= 4; i++) {
            System.out.println("Nombre del estudiante: ");
            nombre = tcl.nextLine();
            System.out.println("Promedio de ciclo: ");
            promedio = tcl.nextDouble();
            tcl.nextLine();
            if (promedio < 7)
                estado = "Reprobado";
            else
                estado = "Aprobado";
            reporte += nombre + "\t" + promedio + "\t" + estado + "\n";
        }
        System.out.println(reporte);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Nombre del estudiante: 
Marcos
Promedio de ciclo: 
10
Nombre del estudiante: 
Rodrigo
Promedio de ciclo: 
6,9
Nombre del estudiante: 
Angel
Promedio de ciclo: 
7
Nombre del estudiante: 
Anderson
Promedio de ciclo: 
5
NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO
Marcos	                10.0	       Aprobado
Rodrigo	                6.9	       Reprobado
Angel	                7.0	       Aprobado
Anderson	        5.0	       Reprobado
BUILD SUCCESSFUL (total time: 1 minute 18 seconds)
 */