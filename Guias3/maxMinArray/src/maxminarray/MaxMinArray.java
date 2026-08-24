/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package maxminarray;
//GUIA03: JAIME ANTONIO ABREGO RAMIREZ
import java.util.Scanner;

public class MaxMinArray {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        int[] numeros = new int[5];

        // Ingreso de números
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese número " + (i+1) + ": ");
            numeros[i] = sc.nextInt();
        }

        // Inicializar valores
        int max = numeros[0];
        int min = numeros[0];
        int posMax = 0;
        int posMin = 0;

        // Buscar máximo y mínimo
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > max) {
                max = numeros[i];
                posMax = i;
            }
            if (numeros[i] < min) {
                min = numeros[i];
                posMin = i;
            }
        }

        // Mostrar resultados
        System.out.println("\nMáximo: " + max + " en posición " + posMax);
        System.out.println("Mínimo: " + min + " en posición " + posMin);

        sc.close();
    }
}