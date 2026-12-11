package parqueadero.modelo;

import parqueadero.util.FormatoMoneda;

public class Cliente {

    protected String nombre;
    protected String correo;
    protected boolean estudiante;
    protected double totalPagado;

    public Cliente(String nombre, String correo, boolean estudiante) {
        this.nombre = nombre;
        this.correo = correo;
        this.estudiante = estudiante;
    }

    public void pagar(double valor) {
        totalPagado = totalPagado + valor;
    }
        public double aplicarDescuento(double valor) {
        if (estudiante) {
            return valor - (valor * 0.10);
        }
        return valor;
    }

    public String describirValor(double valor) {
        return FormatoMoneda.pesos(valor);
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public boolean isEstudiante() {
        return estudiante;
    }

    public double getTotalPagado() {
        return totalPagado;
    }
}
