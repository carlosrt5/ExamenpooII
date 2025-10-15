/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author cr430
 */
// aqui utilizo abstrac
public abstract class CuentaBase {

    //privamos una variable
    private double montoActual;

 
    public CuentaBase(double apertura) {
        this.montoActual = apertura;
    }

    //genera los getter and setter
    public double getMontoActual() {
        return montoActual;
    }

    protected void setMontoActual(double montoActual) {
        this.montoActual = montoActual;
    }

   
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            this.montoActual += cantidad;
            System.out.println("Deposito exitoso de " + cantidad);
        } else {
            System.out.println("La cantidad  debe ser positiva.");
        }
    }

   
    public void mostrarSaldo() {
        System.out.println("El saldo actual es" + this.montoActual);
    }
}
