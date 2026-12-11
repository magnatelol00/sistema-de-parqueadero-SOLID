package parqueadero.pago;

public interface MedioPago {

    String getNombre();

    String getEtiquetaCaja();

    double aplicarRecargo(double valor);

    String generarReferencia();
}