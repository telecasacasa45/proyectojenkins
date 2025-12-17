/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication1;

import java.util.Scanner;




public class ContadorDeEspacios {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Introduce una frase: ");
        String frase = scanner.nextLine();
        scanner.close(); 

        int contadorDeEspacios = 0;
        
      
        for (int i = 0; i < frase.length(); i++) {
            
            if (frase.charAt(i) == ' ') {
                contadorDeEspacios++;
            }
        }

        System.out.println("El número de espacios en la frase es: " + contadorDeEspacios);
    }
}

    


      
      

      
