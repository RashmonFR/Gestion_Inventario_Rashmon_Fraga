package gestioninventario;

/**
 * Clase derivada que representa una refacción eléctrica.
 * Hereda los atributos y métodos generales de Producto.
 *
 * @author Rashmon Bentzamin Fraga Rodríguez
 */
public class RefaccionElectrica extends Producto {

    private double voltaje;

    public RefaccionElectrica(String codigo, String nombre,
            int stock, double precioUnitario,
            double voltaje) {

        super(codigo, nombre, stock, precioUnitario);
        this.voltaje = voltaje;
    }

    public double getVoltaje() {
        return voltaje;
    }

    public void setVoltaje(double voltaje) {
        this.voltaje = voltaje;
    }

    @Override
    public String obtenerTipo() {
        return "Refacción Eléctrica";
    }

    @Override
    public void mostrarInformacion() {

        super.mostrarInformacion();

        System.out.println("Tipo: " + obtenerTipo());
        System.out.println("Voltaje: " + voltaje + " V");
        System.out.println("--------------------------------");
    }
}

