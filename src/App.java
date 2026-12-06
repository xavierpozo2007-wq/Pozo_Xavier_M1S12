import modelo.*;

/*
 * Autor: Xavier Alexander Pozo Guevara
 * Fecha: 16/11/2026
 * Declaración de IA:
 * - Herramienta: Google Gemini
 * - Propósito: Apoyo en la estructura de pruebas polimórficas con Producto[] e instanceof.
 * - Partes revisadas: Arreglo de productos, filtro instanceof y los 5 casos de prueba de despacho.
 * - Verificación: Ejecución completa en IntelliJ IDEA revisando cada salida en consola.
 */
public class App {
    public static void main(String[] args) {
        System.out.println("   1. Creacion de productos    ");
        Producto p1 = new Producto("P01", "Arroz 5kg", 20);
        ProductoPerecible p2 = new ProductoPerecible("P02", "Leche", 15, 5);
        Medicina p3 = new Medicina("P03", "Amoxicilina", 12, 45, true);
        Ropa p4 = new Ropa("P04", "Chaqueta", 8, "M", "Buen estado");
        ArticuloAseo p5 = new ArticuloAseo("P05", "Cloro", 10, true);
        ProductoPerecible p6 = new ProductoPerecible("P06", "Yogurt", 6, 0);

        // Arreglo polimorfico con todos los productos
        Producto[] lista = {p1, p2, p3, p4, p5, p6};

        System.out.println("    2. Lista de productos    ");
        for (Producto p : lista) {
            System.out.println(p);
        }

        System.out.println("    3. Solo productos perecibles ");
        for (Producto p : lista) {
            if (p instanceof ProductoPerecible perecible) {
                System.out.println(perecible.getNombre() + " -> caduca en " + perecible.getDiasParaCaducar() + " dias (alerta: " + perecible.diasAlerta() + ")");
            }
        }

        System.out.println("    4. Pruebas de despacho    ");
        // Prueba 1: normal
        System.out.println("Prueba 1 (Leche -5): " + p2.despachar(5) + " | Quedan: " + p2.getCantidad());
        // Prueba 2: limite (maximo 3 unidades con receta)
        System.out.println("Prueba 2 (Medicina -3): " + p3.despachar(3) + " | Quedan: " + p3.getCantidad());
        // Prueba 3: error (mas de 3 con receta)
        System.out.println("Prueba 3 (Medicina -4): " + p3.despachar(4) + " | Quedan: " + p3.getCantidad());
        // Prueba 4: error (producto caducado)
        System.out.println("Prueba 4 (Yogurt -2): " + p6.despachar(2) + " | Quedan: " + p6.getCantidad());
        // Prueba 5: normal con aviso (aseo toxico)
        System.out.println("Prueba 5 (Cloro -2): " + p5.despachar(2) + " | Quedan: " + p5.getCantidad());
    }
}