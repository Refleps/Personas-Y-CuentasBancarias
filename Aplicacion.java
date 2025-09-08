import clases.CuentaBancaria;
import clases.Persona;

public class Aplicacion {
    
    public static void main(String[] args) {
        Persona usuario1 = new Persona("Matias", 40);
        Persona usuario2 = new Persona("Juan", 35);
        Persona usuario3 = new Persona("Lucía", 20);

        CuentaBancaria cuenta1 = new CuentaBancaria(8000, usuario1);
        CuentaBancaria cuenta2 = new CuentaBancaria(5000, usuario2);
        CuentaBancaria cuenta3 = new CuentaBancaria(2000, usuario3);

        CuentaBancaria.getCuentasBancarias().add(cuenta1);
        CuentaBancaria.getCuentasBancarias().add(cuenta2);
        CuentaBancaria.getCuentasBancarias().add(cuenta3);

        cuenta1.depositar(2000);
        cuenta1.retirar(5000);

        cuenta2.depositar(7000);
        cuenta2.retirar(2000);

        cuenta3.depositar(15000);
        cuenta3.retirar(5000);

        System.out.println("Tu saldo actual es de: ");
        System.out.println(usuario1.getNombre() + ": $ " + cuenta1.getSaldo());

        System.out.println("Tu saldo actual es de: ");
        System.out.println(usuario2.getNombre() + ": $ " + cuenta2.getSaldo());

        System.out.println("Tu saldo actual es de: ");
        System.out.println(usuario3.getNombre() + ": $ " + cuenta3.getSaldo());

        CuentaBancaria.imprimeInformacionDeTodasLasCuentas();
    }
}
