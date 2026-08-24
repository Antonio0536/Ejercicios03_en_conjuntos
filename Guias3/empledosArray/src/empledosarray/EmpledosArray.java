/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package empledosarray;

import java.util.Scanner;

//EJERCICIO3  GUIA3: JAIME ANTONIO ABREGO RAMIREZ
public class EmpledosArray {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        String[] nombres = new String[5];
        String[] cargos = new String[5];
        double[] sueldos = new double[5];

        for (int i = 0; i < 5; i++) {
            System.out.println("Empleado " + (i + 1));
            System.out.print("Nombre: ");
            nombres[i] = sc.nextLine();

            System.out.print("Cargo: ");
            cargos[i] = sc.nextLine();

            System.out.print("Sueldo: ");
            sueldos[i] = sc.nextDouble();
            sc.nextLine();
        }

        System.out.println("\nInformacion de empleados:");
        for (int i = 0; i < 5; i++) {
            System.out.println("Empleado " + (i + 1) + ": " +
                               "Nombre = " + nombres[i] +
                               ", Cargo = " + cargos[i] +
                               ", Sueldo = $" + sueldos[i]);
        }
    }
}