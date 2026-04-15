/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller_6;

/**
 *
 * @author ASUS
 */
public class Ejercicio3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
         Banco cuenta = new Banco(1000);

        cuenta.depositar(500);
        cuenta.retirar(200);

        System.out.println("Saldo actual: " + cuenta.getSaldo());

        // ❌ Esto ya NO es posible:
        // cuenta.saldo = 9999999;
    }
    
}
