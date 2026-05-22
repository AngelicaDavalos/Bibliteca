public class Multa {

    private double monto;
    private int diasRetraso;

    public Multa(int diasRetraso) {
        this.diasRetraso = diasRetraso;
        this.monto = calcularMulta();
    }

    public double calcularMulta() {
        return diasRetraso * 1000;
    }

    @Override
    public String toString() {
        return "Días de retraso: " + diasRetraso +
                " | Multa total: $" + monto;
    }
}