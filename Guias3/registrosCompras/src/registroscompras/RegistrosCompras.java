/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registroscompras;
//GUIA03: JAIME ANTONIO ABREGO RAMIREZ
import java.util.Scanner;
import java.util.ArrayList;

public class RegistrosCompras {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         ArrayList<String> productos = new ArrayList<>();
        ArrayList<Double> precios = new ArrayList<>();
        
        System.out.println("Ingrese productos y precios y al finalizar escriba fin ");
        
        while (true){
            System.out.println("Producto: ");
            String pro = sc.nextLine();
            if (pro.equalsIgnoreCase("fin")) break;
            
            System.out.println("Precio: ");
            double pre = sc.nextDouble(); 
            sc.nextLine(); //Para limpiar el buffer
            
            productos.add(pro);
            precios.add(pre);
        }
        //Mostramos las listas de compras
        double total = 0;
        System.out.println("\nLista de compras: ");
        for(int i = 0; i < productos.size(); i++){
            System.out.println(productos.get(i) + " --> $" + precios.get(i));
            total += precios.get(i);
        }
        System.out.println("Total de la compra: $" + total);
    }
    
}
