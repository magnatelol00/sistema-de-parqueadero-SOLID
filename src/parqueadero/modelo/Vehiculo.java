package parqueadero.modelo;

public abstract class Vehiculo {

    protected String identificador;
    protected String tipo;

    public Vehiculo(String identificador, String tipo) {
        this.identificador = identificador;
        this.tipo = tipo;
    }

    public String getIdentificador() {
        return identificador;
    }

    public String getTipo() {
        return tipo;
    }

    public abstract int getCupos();

    public abstract double getTarifaPorHora();

    public double calcularValor(long horas) {
        return horas * getTarifaPorHora();
    }
}