public class CuentaCorriente extends CuentaBancaria{

    public CuentaCorriente(int numeroCuenta, String titular, double saldo){
        super(numeroCuenta, titular, saldo);
    }

    @Override
    public void retirar(double monto){
        if (monto > 0 && (getSaldo() - monto) >= -500) {
            setSaldo(getSaldo() - monto);
        } else {
            System.out.println("Sobregiro excedido.");
        }
    }

    @Override
    public double calcularInteresMensual() {
        return 0;
    }
}
