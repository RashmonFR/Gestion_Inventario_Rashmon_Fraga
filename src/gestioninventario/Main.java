package gestioninventario;

/**
 * Clase principal del sistema de gestión de inventarios.
 * Aquí se crean objetos de distintas subclases y se demuestra
 * el uso del polimorfismo.
 *
 * @author Rashmon Bentzamin Fraga Rodríguez
 */
public class Main {

    public static void main(String[] args) {

        // Se crea el inventario.
        Inventario inventario = new Inventario();

        // Objetos de diferentes clases derivadas.
        Producto mecanica = new RefaccionMecanica(
                "MEC-001",
                "Rodamiento industrial",
                12,
                450.00,
                "Acero inoxidable"
        );

        Producto electrica = new RefaccionElectrica(
                "ELE-002",
                "Motor trifásico",
                6,
                3250.00,
                220
        );

        Producto hidraulica = new RefaccionHidraulica(
                "HID-003",
                "Manguera hidráulica",
                9,
                780.00,
                250
        );

        // Se agregan productos de distintos tipos al mismo inventario.
        inventario.agregarProducto(mecanica);
        inventario.agregarProducto(electrica);
        inventario.agregarProducto(hidraulica);

        System.out.println("SISTEMA DE GESTIÓN DE INVENTARIOS");
        System.out.println("Prueba inicial de polimorfismo");

        // Se muestran todos los productos usando el mismo método.
        inventario.mostrarInventario();

        System.out.println("\n===== MOVIMIENTOS DE INVENTARIO =====");

        // Prueba del método abastecer.
        mecanica.abastecer(5);

        // Prueba de retiro exitoso.
        electrica.retirar(2);

        // Prueba de retiro con stock insuficiente.
        hidraulica.retirar(20);

        System.out.println("\n===== INVENTARIO ACTUALIZADO =====");

        // Se vuelve a mostrar el inventario después de los movimientos.
        inventario.mostrarInventario();
    }
}
