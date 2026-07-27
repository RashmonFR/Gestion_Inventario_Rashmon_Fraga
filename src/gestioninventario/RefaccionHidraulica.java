package gestioninventario;

/**
 * Clase derivada que representa una refacción hidráulica.
 * Hereda los atributos y métodos generales de Producto.
 *
 * @author Rashmon Bentzamin Fraga Rodríguez
 */
public class RefaccionHidraulica extends Producto {

    private double presionMaxima;

    public RefaccionHidraulica(String codigo, String nombre,
            int stock, double precioUnitario,
            double presionMaxima) {

        super(codigo, nombre, stock, precioUnitario);
        this.presionMaxima = presionMaxima;
    }

    public double getPresionMaxima() {
        return presionMaxima;
    }

    public void setPresionMaxima(double presionMaxima) {
        this.presionMaxima = presionMaxima;
    }

    @Override
    public String obtenerTipo() {
        return "Refacción Hidráulica";
    }

    @Override
    public void mostrarInformacion() {

        super.mostrarInformacion();

        System.out.println("Tipo: " + obtenerTipo());
        System.out.println("Presión máxima: " + presionMaxima + " bar");
        System.out.println("--------------------------------");
    }
}
