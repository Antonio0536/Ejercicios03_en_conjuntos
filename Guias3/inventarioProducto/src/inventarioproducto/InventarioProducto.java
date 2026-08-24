/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package inventarioproducto;

import java.util.Scanner;

//GUIA03: JAIME ANTONIO ABREGO RAMIREZ
public class InventarioProducto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el numero de productos: ");
        int n = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        // Matriz con 3 columnas: nombre, precio, cantidad
        String[][] inventario = new String[n][3];

        // Ingreso de datos
        for (int i = 0; i < n; i++) {
            System.out.print("Nombre del producto: ");
            inventario[i][0] = sc.nextLine();

            System.out.print("Precio: ");
            inventario[i][1] = sc.nextLine();

            System.out.print("Cantidad: ");
            inventario[i][2] = sc.nextLine();
        }

        // Mostrar inventario y calcular valor total
        double total = 0;
        System.out.println("\nInventario:");
        for (int i = 0; i < n; i++) {
            String nombre = inventario[i][0];
            double precio = Double.parseDouble(inventario[i][1]);
            int cantidad = Integer.parseInt(inventario[i][2]);

            System.out.println(nombre + " --> Precio: $" + precio + " --> Cantidad: " + cantidad);
            total += precio * cantidad;
        }

        System.out.println("Valor total del inventario: $" + total);
        sc.close();
    }
}