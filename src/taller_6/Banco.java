/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_6;

/**
 *
 * @author ASUS
 */
/*public class Banco {
    
    protected double saldo;

    Banco(double saldo) {
        this.saldo = saldo; // al no tener validacion corre el riesgo de saldo en negativo, manipulacion directa del dinero etc.
    }
    
}*/

// la forma correcta sedria colocnado validaciones

class Banco {
    private double saldo;

    Banco(double saldoInicial) {
        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        } else {
            this.saldo = 0;
        }
    }

    // Getter
    double getSaldo() {
        return saldo;
    }

    // Método para depositar
    void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
        } else {
            System.out.println("Cantidad inválida");
        }
    }

    // Método para retirar
    void retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
        } else {
            System.out.println("No se puede retirar esa cantidad");
        }
    }
}
