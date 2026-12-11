package parqueadero.caja;

import parqueadero.util.FormatoMoneda;

public class Caja {

    private double totalEfectivo = 0;
    private double totalTarjeta = 0;
    private double totalNequi = 0;

    public void registrarEfectivo(double valor) {
        totalEfectivo = totalEfectivo + valor;
    }

    public void registrarTarjeta(double valor) {
        totalTarjeta = totalTarjeta + valor;
    }

    public void registrarNequi(double valor) {
        totalNequi = totalNequi + valor;
    }

    public void cerrar() {
        double total = totalEfectivo + totalTarjeta + totalNequi;
        System.out.println("======= CIERRE DE CAJA =======");
        System.out.println("Efectivo: " + FormatoMoneda.pesos(totalEfectivo));
        System.out.println("Tarjeta:  " + FormatoMoneda.pesos(totalTarjeta));
        System.out.println("Nequi:    " + FormatoMoneda.pesos(totalNequi));
        System.out.println("Total:    " + FormatoMoneda.pesos(total));
        System.out.println("==============================");
        System.out.println();
        totalEfectivo = 0;
        totalTarjeta = 0;
        totalNequi = 0;
    }
}