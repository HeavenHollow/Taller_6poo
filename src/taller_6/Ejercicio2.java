/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller_6;

/**
 *
 * @author ASUS
 */
public class Ejercicio2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
         Vehiculo v = new Vehiculo("Terrestre", "Toyota");

        // ✅ permitido porque está en el mismo paquete
        System.out.println(v.tipo);
        System.out.println(v.marca);

        Moto m = new Moto("Deportiva", "Yamaha", 600);
        m.mostrarMoto();
    }
    
}
