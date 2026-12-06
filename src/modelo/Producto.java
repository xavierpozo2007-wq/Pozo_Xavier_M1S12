package modelo;

/*
 * Autor: Xavier Alexander Pozo Guevara
 * Fecha: 16/11/2026
 * Declaración de IA:
 * - Herramienta: Google Gemini
 * - Propósito: Apoyo en la estructura base de la superclase Producto.
 * - Partes revisadas: Constructor, validaciones básicas, diasAlerta(), despachar() y toString().
 * - Verificación: Compilación y pruebas en IntelliJ IDEA.
 */
public class Producto {
    private String id;
    private String nombre;
    private int cantidad;

    public Producto(String id, String nombre, int cantidad) {
        this.id = id;
        if (nombre == null || nombre.trim().isEmpty()) {
            this.nombre = "Sin nombre";
        } else {
            this.nombre = nombre;
        }
        if (cantidad < 0) {
            this.cantidad = 0;
        } else {
            this.cantidad = cantidad;
        }
        System.out.println("Constructor Producto: " + this.nombre);
    }

    public int diasAlerta() {
        return 0;
    }

    public boolean despachar(int monto) {
        if (monto > 0 && monto <= cantidad) {
            cantidad = cantidad - monto;
            return true;
        }
        return false;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    @Override
    public String toString() {
        return "Producto: " + nombre + " (ID: " + id + ", Stock: " + cantidad + ")";
    }
}