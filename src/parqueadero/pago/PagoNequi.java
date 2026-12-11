package parqueadero.pago;

public class PagoNequi implements MedioPago {

    private int consecutivo = 1000;

    @Override
    public String getNombre() {
        return "NEQUI";
    }

    @Override
    public String getEtiquetaCaja() {
        return "Nequi:    ";
    }

    @Override
    public double aplicarRecargo(double valor) {
        return valor;
    }

    @Override
    public String generarReferencia() {
        consecutivo++;
        return "NEQUI-" + consecutivo;
    }
}