package modelo;

/*
 * Autor: Xavier Alexander Pozo Guevara
 * Fecha: 16/11/2026
 * Declaración de IA:
 * - Herramienta: Google Gemini
 * - Propósito: Apoyo en la implementación de la subclase Ropa con herencia y @Override.
 * - Partes revisadas: Constructor con super(...), validación de estado en despachar() y toString().
 * - Verificación: Compilación y pruebas en IntelliJ IDEA.
 */
public class Ropa extends Producto {
    private String talla;
    private String estado;

    public Ropa(String id, String nombre, int cantidad, String talla, String estado) {
        super(id, nombre, cantidad);
        this.talla = talla;
        this.estado = estado;
        System.out.println("Ropa: talla " + talla + ", estado " + estado);
    }

    @Override
    public int diasAlerta() {
        return super.diasAlerta();
    }

    @Override
    public boolean despachar(int monto) {
        if (estado.equalsIgnoreCase("Dañada")) {
            System.out.println("No se puede despachar " + getNombre() + " porque esta dañada.");
            return false;
        }
        return super.despachar(monto);
    }

    public String getTalla() {
        return talla;
    }

    public String getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return super.toString() + " - Ropa (Talla: " + talla + ", Estado: " + estado + ")";
    }
}