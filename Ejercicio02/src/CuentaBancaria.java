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

    public void depositar(double nuevoIngreso){
        if(nuevoIngreso > 0){
            saldo += nuevoIngreso;
            System.out.println("Depósito realizado con éxito.");
        } else {
            System.out.println("El depósito no puede ser negativo.");
        }
    }

    public void retirar(double valorRetirar){
        if(valorRetirar <= 0){
            System.out.println("Monto inválido.");
            return;
        }
        double valorConRetiro = saldo - valorRetirar;
        if(valorConRetiro < 0){
            System.out.println("Retiro inválido.");
        } else {
            saldo = valorConRetiro;
            System.out.println("Dinero retirado exitosamente.");
        }
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }


//Las hijas pueden modificarlo pero no desde afuera

    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }



    public abstract double calcularInteresMensual();

//Mostrar datos


    public void mostrarReporte(){
        System.out.println("Número de cuenta: " + getNumeroCuenta());
        System.out.println("Titular: " + getTitular());
        System.out.println("Saldo actual: " + getSaldo());
        System.out.println("Interés mensual: " + calcularInteresMensual());
    }
}
