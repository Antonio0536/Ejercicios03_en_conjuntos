/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ordenararray;
//GUIA03: JAIME ANTONIO ABREGO RAMIREZ
import java.util.Arrays;

public class OrdenarArray {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         int[] numeros = {1, 5, 8, 9, 2, 3, 1};

        Arrays.sort(numeros);
        System.out.println("Orden de menor a mayor: " + Arrays.toString(numeros));

        System.out.print("Orden de mayor a menor: [");
        for (int i = numeros.length - 1; i >= 0; i--) {
            System.out.print(numeros[i]);
            if (i > 0) System.out.print(", ");
        }
        System.out.println("]");
    }
}