abstract class CuentaBancaria {
    private int numeroCuenta;
    private String titular;
    private double saldo;

    public CuentaBancaria(int numeroCuenta, String titular, double saldo){
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }

    /*
    Métodos comunes:
    depositar()
    retirar()
    getters
    método abstracto calcularInteresMensual()
    */

    double depositar(double nuevoIngreso){
        if(nuevoIngreso > 0){
            saldo = saldo + nuevoIngreso;
            return saldo;
        } else {
            System.out.println("EL DEPOSITO NO PUEDE SER NEGATIVO!");
            return saldo;
        }
    }

    double retirar(double valorRetirar){
        double valorConRetiro = saldo - valorRetirar;
        if(valorConRetiro < 0){
            System.out.println("Retiro invalido!");
            return saldo;
        }else{
            System.out.println("Dinero retirado exitosamente!");
            saldo = valorConRetiro;
            return saldo;
        }
    }

    
}
