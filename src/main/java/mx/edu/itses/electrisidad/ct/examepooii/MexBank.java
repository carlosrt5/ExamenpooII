
package mx.edu.itses.electrisidad.ct.examepooii;

import clases.CuentaDeAhorro;
import clases.TarjetaCredito;
import clases.TarjetaDebito;




/**
 *
 * @author cr430
 */
public class MexBank  {

   
   
    public static void main(String[] args) {
        
        System.out.println("  Tarjeta de Debito ");
        TarjetaDebito miDebito = new TarjetaDebito(  12000);
        miDebito.mostrarSaldo();
        miDebito.depositar(700);
        miDebito.mostrarSaldo();
        miDebito.retirar(300);
        miDebito.mostrarSaldo();
        System.out.println("\n");

        System.out.println("  Cuenta de Ahorro");
        CuentaDeAhorro miAhorro = new CuentaDeAhorro(10000);
        miAhorro.mostrarSaldo();
        miAhorro.invertir();
        miAhorro.mostrarSaldo();
        System.out.println("\n");

       System.out.println("  Tarjeta de Credito ");
        
        TarjetaCredito miCredito = new TarjetaCredito(-3000);
        miCredito.mostrarSaldo();
        miCredito.depositar(300); 
        miCredito.mostrarSaldo();
        miCredito.sumaInteres(); 
        miCredito.mostrarSaldo();
    }
}
