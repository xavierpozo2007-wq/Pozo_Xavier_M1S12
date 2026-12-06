package modelo;

/*
 * Autor: Xavier Alexander Pozo Guevara
 * Fecha: 16/11/2026
 * Declaración de IA:
 * - Herramienta: Google Gemini
 * - Propósito: Apoyo en el uso de herencia (extends), super(...) y @Override.
 * - Partes revisadas: Constructor, diasAlerta(), validación de caducidad en despachar() y toString().
 * - Verificación: Compilación y pruebas en IntelliJ IDEA.
 */
public class ProductoPerecible extends Producto {
    private int diasParaCaducar;

    public ProductoPerecible(String id, String nombre, int cantidad, int diasParaCaducar) {
        super(id, nombre, cantidad);
        this.diasParaCaducar = diasParaCaducar;
        System.out.println("ProductoPerecible: caduca en " + diasParaCaducar + " dias");
    }

    @Override
    public int diasAlerta() {
        return 7;
    }

    @Override
    public boolean despachar(int monto) {
        if (diasParaCaducar <= 0) {
            System.out.println("No se puede despachar " + getNombre() + " porque ya caduco.");
            return false;
        }
        return super.despachar(monto);
    }

    public int getDiasParaCaducar() {
        return diasParaCaducar;
    }

    @Override
    public String toString() {
        return super.toString() + " - Perecible (Caduca en " + diasParaCaducar + " dias)";
    }
}