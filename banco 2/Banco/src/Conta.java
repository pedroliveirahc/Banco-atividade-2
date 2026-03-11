public class Conta {

    private int numero;
    private Titular titular;
    private double saldo;

    public Conta(int numero, Titular titular) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = 0;
    }

    public int getNumero() {
        return numero;
    }

    public Titular getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public boolean sacar(double valor) {

        if (valor <= saldo) {
            saldo = saldo - valor;
            return true;
        }

        return false;
    }

    public void depositar(double valor) {
        saldo = saldo + valor;
    }

    public boolean transferir(Conta destino, double valor) {

        if (valor <= saldo) {
            saldo = saldo - valor;
            destino.depositar(valor);
            return true;
        }

        return false;
    }

}