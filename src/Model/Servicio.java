package Model;



    public abstract class Servicio {

        protected double consumo;
        protected double tarifa;

        public Servicio(double consumo, double tarifa) {
            this.consumo = consumo;
            this.tarifa = tarifa;
        }

        // Cada servicio implementa su cálculo
        public abstract double calcularTotal();

    }
