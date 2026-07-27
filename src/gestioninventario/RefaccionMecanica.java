package gestioninventario;

/**
 * Clase derivada que representa una refacción mecánica.
 * Hereda los atributos y métodos de Producto.
 *
 * @author Rashmon Bentzamin Fraga Rodríguez
 */
public class RefaccionMecanica extends Producto {

    private String material;

    public RefaccionMecanica(String codigo, String nombre,
            int stock, double precioUnitario,
            String material) {

        super(codigo, nombre, stock, precioUnitario);
        this.material = material;

    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    @Override
    public String obtenerTipo() {
        return "Refacción Mecánica";
    }

    @Override
    public void mostrarInformacion() {

        super.mostrarInformacion();

        System.out.println("Tipo: " + obtenerTipo());
        System.out.println("Material: " + material);
        System.out.println("--------------------------------");

    }

}
