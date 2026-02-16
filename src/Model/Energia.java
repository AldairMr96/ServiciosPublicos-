package Model;

public class Energia extends Servicio {

    public Energia(double consumo) {
        super(consumo, 536);
    }

    @Override
    public double calcularTotal() {
        return consumo * tarifa;
    }
}
