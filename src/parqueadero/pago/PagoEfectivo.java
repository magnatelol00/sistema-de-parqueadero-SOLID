package parqueadero.pago;

public class PagoEfectivo implements MedioPago {

    @Override
    public String getNombre() {
        return "EFECTIVO";
    }

    @Override
    public String getEtiquetaCaja() {
        return "Efectivo: ";
    }

    @Override
    public double aplicarRecargo(double valor) {
        return valor;
    }

    @Override
    public String generarReferencia() {
        return "";
    }
}