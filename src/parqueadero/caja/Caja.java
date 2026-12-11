package parqueadero.caja;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import parqueadero.pago.MedioPago;
import parqueadero.util.FormatoMoneda;

public class Caja {

    private Map<MedioPago, Double> totales = new LinkedHashMap<>();

    public Caja(List<MedioPago> medios) {
        for (MedioPago medio : medios) {
            totales.put(medio, 0.0);
        }
    }

    public void registrar(MedioPago medio, double valor) {
        totales.put(medio, totales.get(medio) + valor);
    }

    public void cerrar() {
        double total = 0;
        for (double valor : totales.values()) {
            total = total + valor;
        }
        System.out.println("======= CIERRE DE CAJA =======");
        for (Map.Entry<MedioPago, Double> entrada : totales.entrySet()) {
            System.out.println(entrada.getKey().getEtiquetaCaja() + FormatoMoneda.pesos(entrada.getValue()));
        }
        System.out.println("Total:    " + FormatoMoneda.pesos(total));
        System.out.println("==============================");
        System.out.println();
        for (MedioPago medio : totales.keySet()) {
            totales.put(medio, 0.0);
        }
    }
}