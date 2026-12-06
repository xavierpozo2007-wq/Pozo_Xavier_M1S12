package modelo;

/*
 * Autor: Xavier Alexander Pozo Guevara
 * Fecha: 16/11/2026
 * Declaración de IA:
 * - Herramienta: Google Gemini
 * - Propósito: Apoyo en la herencia multinivel (hereda de ProductoPerecible) y sobrescritura.
 * - Partes revisadas: Constructor con super(...), límite de despacho con receta, diasAlerta() y toString().
 * - Verificación: Compilación y pruebas en IntelliJ IDEA.
 */
public class Medicina extends ProductoPerecible {
    private boolean requiereReceta;

    public Medicina(String id, String nombre, int cantidad, int diasParaCaducar, boolean requiereReceta) {
        super(id, nombre, cantidad, diasParaCaducar);
        this.requiereReceta = requiereReceta;
        System.out.println("Medicina: receta = " + requiereReceta);
    }

    @Override
    public int diasAlerta() {
        return 30;
    }

    @Override
    public boolean despachar(int monto) {
        // Si necesita receta solo se entregan maximo 3 unidades
        if (requiereReceta && monto > 3) {
            System.out.println("No se puede despachar mas de 3 unidades de " + getNombre() + " (requiere receta).");
            return false;
        }
        return super.despachar(monto);
    }

    public boolean isRequiereReceta() {
        return requiereReceta;
    }

    @Override
    public String toString() {
        return super.toString() + " - Medicina (Receta: " + requiereReceta + ")";
    }
}