import java.util.Scanner;
/**
 * Ejercicio 05: "Equipo de futbol: Generar una solución que permita ingresar
 * jugadores de fútbol; por cada jugador se debe solicitar: nombre, posición,
 * edad y estatura. El ciclo termina cuando el usuario lo decida. Imprimir
 * el reporte usando una cadena de acumulación.
 * Listado de Jugadores
 * 1. Alexander Dominguez -Arquero-, edad 32, estatura 1.95
 * 2. Xavier Arreaga -Defensa-, edad 24, estatura 1.85
 * 3. Moisés Caicedo -Mediocentro-, edad 19, estatura 1.88
 * 4. Ángel Mena -Delantero-, edad 32, estatura 1.75
 * 5. Michael Estrada -Delantero-, edad 27, estatura 1.93
 * Promedio de edades:  26.8
 * Promedio de estaturas: 1.87"
 * @author David Acaro
 * @version 1.0
 */
public class Ejercicio05_EquipoDeFutbol {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre, posicion, resp, reporte = "Listado de Jugadores\n";
        int edad, sumEdad = 0, cont = 0;
        double estatura, sumEstatura = 0;
        do {
            System.out.println("Nombre del jugador: ");
            nombre = tcl.nextLine();
            System.out.println("Posición: ");
            posicion = tcl.nextLine();
            System.out.println("Edad: ");
            edad = tcl.nextInt();
            System.out.println("Estatura: ");
            estatura = tcl.nextDouble();
            tcl.nextLine();
            cont++;
            sumEdad += edad;
            sumEstatura += estatura;
            reporte += cont + ". " + nombre + " -" + posicion + "-, edad "
                    + edad
                    + ", estatura " + estatura + "\n";
            System.out.println("Desea continuar (s/n): ");
            resp = tcl.nextLine();
        } while (resp.equals("s"));
        reporte += "Promedio de edades: " + (double) sumEdad / cont + "\n";
        reporte += "Promedio de estaturas: " + sumEstatura / cont;
        System.out.println(reporte);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Nombre del jugador: 
Alexander Dominguez
Posici�n: 
Arquero
Edad: 
32
Estatura: 
1,95
Desea continuar (s/n): 
s
Nombre del jugador: 
Xavier Arreaga
Posici�n: 
Defensa
Edad: 
24
Estatura: 
1,85
Desea continuar (s/n): 
s
Nombre del jugador: 
Moises Caicedo
Posici�n: 
Mediocentro
Edad: 
19
Estatura: 
1,88
Desea continuar (s/n): 
s
Nombre del jugador: 
Angel Mena
Posici�n: 
Delantero
Edad: 
32
Estatura: 
1,75
Desea continuar (s/n): 
s
Nombre del jugador: 
Michael Estrada
Posici�n: 
Delantero
Edad: 
27
Estatura: 
1,93
Desea continuar (s/n): 
n
Listado de Jugadores
1. Alexander Dominguez -Arquero-, edad 32, estatura 1.95
2. Xavier Arreaga -Defensa-, edad 24, estatura 1.85
3. Moises Caicedo -Mediocentro-, edad 19, estatura 1.88
4. Angel Mena -Delantero-, edad 32, estatura 1.75
5. Michael Estrada -Delantero-, edad 27, estatura 1.93
Promedio de edades: 26.8
Promedio de estaturas: 1.8719999999999999
BUILD SUCCESSFUL (total time: 2 minutes 35 seconds)
 */