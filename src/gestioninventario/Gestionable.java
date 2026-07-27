package gestioninventario;

/**
 * Interfaz que define las operaciones básicas
 * para administrar un producto dentro del inventario.
 *
 * @author Rashmon Bentzamin Fraga Rodríguez
 */
public interface Gestionable {

    // Agrega unidades al inventario.
    void abastecer(int cantidad);

    // Retira unidades del inventario.
    boolean retirar(int cantidad);

    // Calcula el valor total del producto.
    double calcularValorTotal();

    // Muestra la información del producto.
    void mostrarInformacion();
}