
package clases;

/**
 *
 * @author cr430
 */
//aqui utilizo herencia
public class CuentaDeAhorro extends CuentaBase {

   //constructor
    public CuentaDeAhorro(double Monto) {
        super(Monto);
    }

   
    public double invertir() {
        if (getMontoActual() > 0) {
            double ganancia = getMontoActual() * 0.10; //generas ganancias
            setMontoActual(getMontoActual() + ganancia);
            System.out.println("Inversion  con un 10 de recomopensa");
            return ganancia;
        } else {
            System.out.println("No se puede invertir con saldo Insuficiente.");
            return 0;
        }
    }
}