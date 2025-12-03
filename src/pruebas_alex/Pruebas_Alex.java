/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pruebas_alex;

import java.io.BufferedReader; 
import java.io.IOException;
import java.io.InputStreamReader;

public class Pruebas_Alex {


    public static void main(String[] args) throws IOException {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        System.out.print("Introduce una cadena: ");
        int numero = Integer.parseInt(br.readLine());
        int numero2 = numero + 10;
        System.out.println("Tu cadena + 10 = " + numero2);
        
        
      
        
        
        

    }
    
}
