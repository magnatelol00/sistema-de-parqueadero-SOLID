package parqueadero.modelo;

public class Bicicleta extends Vehiculo {

    public Bicicleta(String codigoFicha) {
        super(codigoFicha, "BICICLETA");
    }

    @Override
    public int getCupos() {
        return 5;
    }

    @Override
    public double getTarifaPorHora() {
        return 500;
    }
}