/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller_6;

/**
 *
 * @author ASUS
 */
public class Ejercicio1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Empleado e = new Empleado("Ana", 2000);
        e.mostrarInformacion();

        System.out.println("------------");

        Gerente g = new Gerente("Carlos", 5000, "Ventas");
        g.mostrarInformacion();
    
    }
    
}
