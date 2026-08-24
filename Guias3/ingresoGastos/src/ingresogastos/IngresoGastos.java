/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ingresogastos;
//GUIA03: JAIME ANTONIO ABREGO RAMIREZ
import java.util.ArrayList;
import java.util.Scanner;

public class IngresoGastos {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        ArrayList<String> descripciones = new ArrayList<>();
        ArrayList<Double> montos = new ArrayList<>();

        System.out.println("Ingrese sus gastos mensuales (escriba 'fin' para terminar):");

        while (true) {
            System.out.print("Descripcion del gasto: ");
            String descripcion = sc.nextLine();
            if (descripcion.equalsIgnoreCase("fin")) break;

            System.out.print("Monto: ");
            double monto = sc.nextDouble();
            sc.nextLine(); // limpiar buffer

            descripciones.add(descripcion);
            montos.add(monto);
        }

        // Mostrar lista de gastos
        double total = 0;
        System.out.println("\nLista de gastos:");
        for (int i = 0; i < descripciones.size(); i++) {
            System.out.println(descripciones.get(i) + " --> $" + montos.get(i));
            total += montos.get(i);
        }

        System.out.println("Total gastado: $" + total);
        sc.close();
    }
}