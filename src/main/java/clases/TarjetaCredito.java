
package clases;



/**
 *
 * @author cr430
 */
//aqui utilizo herencia
public class TarjetaCredito extends CuentaBase {

    //constructor
    public TarjetaCredito(double Monto) {
        
        super(Monto);
    }
public double sumaInteres() {
       
        if (getMontoActual() < 0) {
            double interes = getMontoActual() * 0.15; // interes generado
            setMontoActual(getMontoActual() + interes); 
            System.out.println("Se ha sumado un interes del 15 Nuevo saldo: " + getMontoActual());
            return interes;
        } else {
            System.out.println("No se generan intereses en numeros positivos.");
            return 0;
        }
    }
}


    