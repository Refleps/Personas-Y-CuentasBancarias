package clases;

import java.util.ArrayList;

public class CuentaBancaria {
    private double saldo;
    private Persona titular;
    private int numeroCuenta;
    private static ArrayList<CuentaBancaria> cuentasBancarias = new ArrayList<>();
    
    
    public CuentaBancaria (double saldo, Persona titular) {
    this.saldo = saldo;
    this.titular = titular;
    this.numeroCuenta = numeroDeCuentaRandom();

}

    private int numeroDeCuentaRandom() {
        return (int)(Math.random() * 900000) + 100000;
    }

    public double getSaldo() {
        return saldo;
    }

    public Persona getTitular() {
        return titular;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public static ArrayList<CuentaBancaria> getCuentasBancarias() {
        return cuentasBancarias;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setTitular(Persona titular) {
        this.titular = titular;
    }

    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public static void setCuentasBancarias(ArrayList<CuentaBancaria> cuentasBancarias) {
        CuentaBancaria.cuentasBancarias = cuentasBancarias;
    }

    public void depositar (double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Haz depositado exitosamente. El nuevo saldo es " + saldo);
        } else {
            System.out.println("El monto para depositar debe ser mayor que 0");
        }
    }

    public void retirar (double monto) {
        if (this.saldo >= monto) {
            System.out.println("Haz retirado un total de " + monto);
            this.saldo -= monto;
        } else {
            System.out.println("No hay suficiente saldo para retirar");
        }
    }

    public void despliegaInformacion() {
        System.out.println("Nombre titular: " + this.titular.getNombre());
        System.out.println("Saldo en cuenta: " + this.saldo);
        System.out.println("Numero de cuenta: " + this.numeroCuenta);
    }

    public static void imprimeInformacionDeTodasLasCuentas() {
        System.out.println("Cuentas Registradas: ");
        System.out.println(" ---------- ");
        for (CuentaBancaria cuenta : cuentasBancarias) {
            cuenta.despliegaInformacion();
            System.out.println(" ----------- ");
        }
    }
}
