/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calificaciones;
//GUIA03: JAIME ANTONIO ABREGO RAMIREZ
import java.util.Scanner; 

public class Calificaciones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el numero de estudiantes: ");
        int n = sc.nextInt();

        double[] calificaciones = new double[n];

        // Ingreso de calificaciones
        for (int i = 0; i < n; i++) {
            System.out.print("Calificacion del estudiante " + (i+1) + ": ");
            calificaciones[i] = sc.nextDouble();
        }

        // Cálculo de promedio, máximo y mínimo
        double suma = 0;
        double max = calificaciones[0];
        double min = calificaciones[0];

        for (int i = 0; i < n; i++) {
            suma += calificaciones[i];
            if (calificaciones[i] > max) max = calificaciones[i];
            if (calificaciones[i] < min) min = calificaciones[i];
        }

        double promedio = suma / n;

        // Resultados
        System.out.println("\nPromedio: " + promedio);
        System.out.println("Calificacion más alta: " + max);
        System.out.println("Calificacion más baja: " + min);
    }
}