package parqueadero.reporte;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import parqueadero.modelo.Registro;
import parqueadero.util.FormatoMoneda;

public class ReporteMensual {

    private final List<LineaReporte> lineas;

    public ReporteMensual(List<LineaReporte> lineas) {
        this.lineas = lineas;
    }

    public void generar(List<Registro> registros) {
        Map<String, Integer> conteo = new LinkedHashMap<>();
        for (LineaReporte linea : lineas) {
            conteo.put(linea.tipo(), 0);
        }
        double ingresos = 0;
        for (Registro r : registros) {
            conteo.computeIfPresent(r.tipo, (tipo, cantidad) -> cantidad + 1);
            if (!r.activo) {
                ingresos = ingresos + r.valor;
            }
        }
        System.out.println("====== REPORTE MENSUAL =======");
        for (LineaReporte linea : lineas) {
            System.out.println(linea.etiqueta() + conteo.get(linea.tipo()));
        }
        System.out.println("Ingresos:   " + FormatoMoneda.pesos(ingresos));
        System.out.println("==============================");
        System.out.println();
    }
}