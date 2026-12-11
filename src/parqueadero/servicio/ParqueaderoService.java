package parqueadero.servicio;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import parqueadero.caja.Caja;
import parqueadero.impresion.ImpresoraTiquetes;
import parqueadero.modelo.Cliente;
import parqueadero.modelo.Registro;
import parqueadero.modelo.Vehiculo;
import parqueadero.notificacion.Notificador;
import parqueadero.pago.MedioPago;
import parqueadero.reporte.ReporteMensual;
import parqueadero.repositorio.Repositorio;

public class ParqueaderoService {

    private final Repositorio repositorio;
    private final Notificador notificador;
    private final ImpresoraTiquetes impresora;
    private final Caja caja;
    private final ReporteMensual reporte;
    private final Map<String, MedioPago> medios = new LinkedHashMap<>();

    public ParqueaderoService(List<MedioPago> mediosPago, Repositorio repositorio,
            Notificador notificador, ImpresoraTiquetes impresora, Caja caja,
            ReporteMensual reporte) {
        this.repositorio = repositorio;
        this.notificador = notificador;
        this.impresora = impresora;
        this.caja = caja;
        this.reporte = reporte;
        for (MedioPago medio : mediosPago) {
            medios.put(medio.getNombre(), medio);
        }
    }

    public void registrarEntrada(Vehiculo vehiculo, Cliente cliente, LocalDateTime hora) {

        String identificador = vehiculo.getIdentificador();

        if (repositorio.contarActivosPorTipo(vehiculo.getTipo()) >= vehiculo.getCupos()) {
            System.out.println("No hay cupo para " + vehiculo.getTipo() + " (" + identificador + ")");
            System.out.println();
            return;
        }

        Registro registro = new Registro();
        registro.identificador = identificador;
        registro.tipo = vehiculo.getTipo();
        registro.vehiculo = vehiculo;
        registro.cliente = cliente;
        registro.horaEntrada = hora;
        registro.activo = true;
        repositorio.guardar(registro);

        impresora.imprimirEntrada(vehiculo.getTipo(), identificador, cliente, hora);
        System.out.println();
    }

    public void registrarSalida(String identificador, LocalDateTime hora, String medioPago) {
        Registro registro = repositorio.buscarActivo(identificador);
        if (registro == null) {
            System.out.println("No se encontro el vehiculo " + identificador);
            System.out.println();
            return;
        }

        long minutos = Duration.between(registro.horaEntrada, hora).toMinutes();
        long horas = minutos / 60;
        if (minutos % 60 != 0) {
            horas = horas + 1;
        }

        double valor = registro.vehiculo.calcularValor(horas);

        valor = registro.cliente.aplicarDescuento(valor);

        MedioPago medio = medios.get(medioPago);
        if (medio == null) {
            System.out.println("Medio de pago no valido: " + medioPago);
            System.out.println();
            return;
        }
        valor = medio.aplicarRecargo(valor);
        String referencia = medio.generarReferencia();
        caja.registrar(medio, valor);

        registro.cliente.pagar(valor);

        registro.horaSalida = hora;
        registro.valor = valor;
        registro.medioPago = medioPago;
        registro.activo = false;

        impresora.imprimirSalida(registro, horas, referencia);

        if (registro.cliente.getCorreo() != null) {
            notificador.enviar(registro.cliente.getCorreo(), "Salida registrada",
                    "Su vehiculo " + registro.identificador + " salio a las " + hora.toLocalTime() + ".");
        }
        System.out.println();
    }

    public void cerrarCaja() {
        caja.cerrar();
    }

    public void generarReporteMensual() {
        reporte.generar(repositorio.listar());
    }

    public void enviarCorreoPromocional(String mensaje) {
        for (Registro r : repositorio.listar()) {
            if (r.cliente.getCorreo() != null) {
                notificador.enviar(r.cliente.getCorreo(), "Promocion", mensaje);
            }
        }
        System.out.println();
    }
}