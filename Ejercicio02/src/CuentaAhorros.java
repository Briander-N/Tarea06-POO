public class CuentaAhorros extends CuentaBancaria{

    public CuentaAhorros(int numeroCuenta, String titular, double saldo){
        super(numeroCuenta, titular, saldo);

    }

    @Override
    public double calcularInteresMensual() {
        return (getSaldo() * 0.03) / 12;
    }
}
