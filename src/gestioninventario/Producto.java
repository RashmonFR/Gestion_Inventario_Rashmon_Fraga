package gestioninventario;

/**
 * Clase abstracta que representa un producto dentro del sistema
 * de gestión de inventarios.
 * Contiene los atributos y métodos comunes para todas las refacciones.
 *
 * @author Rashmon Bentzamin Fraga Rodríguez
 */
public abstract class Producto implements Gestionable {

    // Atributos comunes
    private String codigo;
    private String nombre;
    private int stock;
    private double precioUnitario;

    /**
     * Constructor para inicializar un producto.
     */
    public Producto(String codigo, String nombre, int stock, double precioUnitario) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.stock = stock;
        this.precioUnitario = precioUnitario;
    }

    // Métodos Get

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    // Métodos Set

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    /**
     * Agrega unidades al inventario.
     */
    @Override
    public void abastecer(int cantidad) {

        if (cantidad > 0) {
            stock += cantidad;
            System.out.println("Se agregaron " + cantidad + " unidades.");
        } else {
            System.out.println("Cantidad no válida.");
        }

    }

    /**
     * Retira unidades del inventario.
     */
    @Override
    public boolean retirar(int cantidad) {

        if (cantidad <= stock) {

            stock -= cantidad;
            return true;

        }

        System.out.println("Stock insuficiente.");
        return false;

    }

    /**
     * Calcula el valor total del inventario.
     */
    @Override
    public double calcularValorTotal() {

        return stock * precioUnitario;

    }

    /**
     * Muestra la información general del producto.
     */
    @Override
    public void mostrarInformacion() {

        System.out.println("--------------------------------");
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Stock: " + stock);
        System.out.println("Precio Unitario: $" + precioUnitario);
        System.out.println("Valor Total: $" + calcularValorTotal());

    }

    /**
     * Cada subclase deberá indicar su tipo de refacción.
     */
    public abstract String obtenerTipo();

}

