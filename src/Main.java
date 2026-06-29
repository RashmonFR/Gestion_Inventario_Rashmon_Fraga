/**
 * Clase principal que contiene el método main para ejecutar la aplicación.
 * Aquí se realiza la instanciación de objetos y la prueba de los métodos.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE INVENTARIO ===");

        // 1. Instanciación usando el constructor parametrizado
        Refaccion refaccion1 = new Refaccion("REF-001", "Chumacera de piso 1 pulgada", 15, 350.00);

        // 2. Instanciación usando el constructor por defecto y setters
        Refaccion refaccion2 = new Refaccion();
        refaccion2.setCodigo("REF-002");
        refaccion2.setNombre("Cadena de transmisión #40");
        refaccion2.setStock(5); // Stock inicial bajo
        refaccion2.setPrecioUnitario(120.00);

        // 3. Mostrar estado inicial de los objetos
        System.out.println("\n--- ESTADO INICIAL DEL INVENTARIO ---");
        refaccion1.mostrarDetalles();
        refaccion2.mostrarDetalles();

        // 4. Prueba de métodos de operación (Abastecimiento y Retiro)
        System.out.println("\n--- EJECUTANDO OPERACIONES EN ALMACÉN ---");

        // Simular retiro exitoso
        refaccion1.retirar(3);

        // Simular intento de retiro inválido por falta de stock
        refaccion2.retirar(10);

        // Simular reabastecimiento para corregir el stock bajo
        refaccion2.abastecer(20);

        // 5. Mostrar estado final reflejando los cambios
        System.out.println("\n--- ESTADO FINAL ACTUALIZADO ---");
        refaccion1.mostrarDetalles();
        refaccion2.mostrarDetalles();
    }
}