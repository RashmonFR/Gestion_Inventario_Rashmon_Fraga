package gestioninventario;

import java.util.ArrayList;

/**
 * Clase que administra los productos registrados
 * dentro del inventario.
 *
 * @author Rashmon Bentzamin Fraga Rodríguez
 */
public class Inventario {

    private ArrayList<Producto> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    /**
     * Agrega un producto al inventario.
     */
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    /**
     * Muestra todos los productos registrados.
     * Aquí se demuestra el polimorfismo.
     */
    public void mostrarInventario() {

        System.out.println("\n========= INVENTARIO =========\n");

        for (Producto producto : productos) {
            producto.mostrarInformacion();
        }

    }

}
