package unidad3;

public class CuentaBancaria {
    String titular;
    Double saldo = 0.0;

    public void ingresar(double cantidad) {
        if (cantidad > 0)
            saldo += cantidad;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public boolean retirar(double cantidad) {
        if (!(cantidad > 0) || cantidad > this.saldo)
            return false;
        else {
            this.saldo -= cantidad;
            return true;
        }
    }

    public boolean transferir(double cantidad, CuentaBancaria destino) {
        if (destino != null && this.retirar(cantidad)) {
            destino.ingresar(cantidad);
            return true;
        } else
            return false;
    }
}
