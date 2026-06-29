/**
 * Clase que representa una refacción dentro del inventario industrial.
 * Aplica los conceptos de encapsulamiento, atributos, constructores y métodos.
 */
public class Refaccion {
    // Atributos de la clase (Definición de variables de instancia)
    private String codigo;
    private String nombre;
    private int stock;
    private double precioUnitario;

    /**
     * Constructor por defecto.
     * Inicializa el objeto con valores base si no se proporcionan parámetros.
     */
    public Refaccion() {
        this.codigo = "PENDIENTE";
        this.nombre = "Sin asignar";
        this.stock = 0;
        this.precioUnitario = 0.0;
    }

    /**
     * Constructor parametrizado.
     * Permite la instanciación de un objeto con datos específicos desde su creación.
     */
    public Refaccion(String codigo, String nombre, int stock, double precioUnitario) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.stock = stock;
        this.precioUnitario = precioUnitario;
    }

    // --- MÉTODOS DE OPERACIÓN (Lógica de negocio) ---

    /**
     * Incrementa el stock actual de la refacción.
     * @param cantidad Cantidad de piezas que ingresan al almacén.
     */
    public void abastecer(int cantidad) {
        if (cantidad > 0) {
            this.stock += cantidad;
            System.out.println("-> Entran " + cantidad + " unidades de " + this.nombre + ".");
        } else {
            System.out.println("-> Error: La cantidad a abastecer debe ser mayor a cero.");
        }
    }

    /**
     * Reduce el stock si existe la disponibilidad suficiente.
     * @param cantidad Cantidad de piezas solicitadas.
     * @return true si se realizó la extracción, false si no hay suficiente stock.
     */
    public boolean retirar(int cantidad) {
        if (cantidad > 0 && cantidad <= this.stock) {
            this.stock -= cantidad;
            System.out.println("-> Salida: Se retiraron " + cantidad + " unidades de " + this.nombre + ".");
            return true;
        } else {
            System.out.println("-> Error: Stock insuficiente o cantidad inválida para " + this.nombre + ".");
            return false;
        }
    }

    /**
     * Calcula el valor monetario total del inventario disponible para esta refacción.
     * @return Multiplicación del stock por el precio unitario.
     */
    public double calcularValorTotal() {
        return this.stock * this.precioUnitario;
    }

    /**
     * Muestra en consola el estado actual de los atributos del objeto.
     */
    public void mostrarDetalles() {
        System.out.println("----------------------------------------");
        System.out.println("Código: " + this.codigo);
        System.out.println("Refacción: " + this.nombre);
        System.out.println("Stock Disponible: " + this.stock + " unidades");
        System.out.println("Precio Unitario: $" + this.precioUnitario);
        System.out.println("Valor del Inventario: $" + calcularValorTotal());
        System.out.println("----------------------------------------");
    }

    // --- GETTERS Y SETTERS (Para acceso controlado a atributos privados) ---

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(double precioUnitario) { this.precioUnitario = precioUnitario; }
}