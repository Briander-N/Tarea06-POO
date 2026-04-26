//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    CuentaBancaria ahorro =
            new CuentaAhorros(1, "Ana Pérez", 1200);

    CuentaBancaria corriente =
            new CuentaCorriente(2, "Luis Gómez", 800);

    CuentaBancaria inversion =
            new CuentaInversion(3, "María López", 7000);


    double interesAhorro = ahorro.calcularInteresMensual();
    double interesCorriente = corriente.calcularInteresMensual();
    double interesInversion = inversion.calcularInteresMensual();

    ahorro.depositar(interesAhorro);
    corriente.depositar(interesCorriente);
    inversion.depositar(interesInversion);

    System.out.println("Cuenta ahorro:");
    System.out.println(ahorro.getTitular());
    System.out.println(ahorro.getSaldo());

    System.out.println("Cuenta corriente:");
    System.out.println(corriente.getTitular());
    System.out.println(corriente.getSaldo());

    System.out.println("Cuenta inversión:");
    System.out.println(inversion.getTitular());
    System.out.println(inversion.getSaldo());

    double total = interesAhorro + interesCorriente + interesInversion;
    System.out.println("Total intereses banco: " + total);
//MOSTRAR REPORTES
    ahorro.mostrarReporte();
    System.out.println("------------------");

    corriente.mostrarReporte();
    System.out.println("------------------");

    inversion.mostrarReporte();
    System.out.println("------------------");

    double totalIntereses =
            ahorro.calcularInteresMensual()
                    + corriente.calcularInteresMensual()
                    + inversion.calcularInteresMensual();

    System.out.println("Total de intereses del banco: " + totalIntereses);
}
