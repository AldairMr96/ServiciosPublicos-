package Model;

public class Agua extends Servicio {

    public Agua(double consumo) {
        super(consumo, 730);
    }

    @Override
    public double calcularTotal() {
        return consumo * tarifa;
    }
}
