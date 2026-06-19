public class Moto implements Alquilable {
    private String cilindrada;
    private double precioBasePorDia;

    public Moto(String cilindrada, double precioBasePorDia) {
        this.cilindrada = cilindrada;
        this.precioBasePorDia = precioBasePorDia;
    }

    @Override
    public double calcularPrecioAlquiler(int dias) {
        double total = precioBasePorDia * dias;
        if (dias > 5) {
            total = total * 0.90; // Solo aplica si es mayor a 5
        }
        return total;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Moto Cilindrada: " + cilindrada + " (Aplica 10% desc. Si se alquila por mas de 5 días)");
    }
}