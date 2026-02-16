package Model;

public class Gas extends Servicio {

    public Gas(double consumo) {
        super(consumo, 710);
    }

    @Override
    public double calcularTotal() {
        return consumo * tarifa;
    }
}
