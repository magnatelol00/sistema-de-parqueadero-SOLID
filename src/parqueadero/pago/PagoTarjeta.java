package parqueadero.pago;

public class PagoTarjeta implements MedioPago {

    @Override
    public String getNombre() {
        return "TARJETA";
    }

    @Override
    public String getEtiquetaCaja() {
        return "Tarjeta:  ";
    }

    @Override
    public double aplicarRecargo(double valor) {
        return valor + (valor * 0.03);
    }

    @Override
    public String generarReferencia() {
        return "";
    }
}