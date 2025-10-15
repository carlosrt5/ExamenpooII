
package clases;

/**
 *
 * @author cr430
 */
//aqui utilizo herencia
public class TarjetaDebito extends CuentaBase {

    //constructor
    public TarjetaDebito(double Monto) {
        super(Monto);
    }

   
    public void retirar(double cantidad) {// si tienes dinero realisamos el retiro si tu cuenta esta negativa
        //no se puede retirar diner
        if (cantidad > 0 && getMontoActual() >= cantidad) {
            setMontoActual(getMontoActual() - cantidad);
            System.out.println("Retiro ecxitoso de: " + cantidad);
        } else {
            System.out.println("no tienes dinebro para el retiro.");
        }
    }

   
}

    