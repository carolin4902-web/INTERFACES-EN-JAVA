public interface Alquilable {
    double calcularPrecioAlquiler(int dias); // <--- DEBE tener la 'l' aquí
    default void mostrarDetalles() {
        System.out.println("Procesando cotización de vehículo...");
    }
}