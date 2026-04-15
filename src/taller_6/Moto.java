/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_6;

/**
 *
 * @author ASUS
 */
class Moto extends Vehiculo {
    int cilindrada;

    Moto(String tipo, String marca, int cilindrada) {
        super(tipo, marca);
        this.cilindrada = cilindrada;
    }

    void mostrarMoto() {
        System.out.println("Tipo: " + tipo);      // ✅ permitido
        System.out.println("Marca: " + marca);    // ✅ permitido
        System.out.println("Cilindrada: " + cilindrada);
    }
}
