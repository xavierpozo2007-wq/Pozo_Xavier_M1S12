package modelo;

/*
 * Autor: Xavier Alexander Pozo Guevara
 * Fecha: 16/11/2026
 * Declaración de IA:
 * - Herramienta: Google Gemini
 * - Propósito: Apoyo en la creación de la subclase ArticuloAseo y su validación de toxicidad.
 * - Partes revisadas: Constructor con super(...), aviso en despachar(), diasAlerta() y toString().
 * - Verificación: Compilación y pruebas en IntelliJ IDEA.
 */
public class ArticuloAseo extends Producto {
    private boolean esToxico;

    public ArticuloAseo(String id, String nombre, int cantidad, boolean esToxico) {
        super(id, nombre, cantidad);
        this.esToxico = esToxico;
        System.out.println("ArticuloAseo: toxico = " + esToxico);
    }

    @Override
    public int diasAlerta() {
        return super.diasAlerta();
    }

    @Override
    public boolean despachar(int monto) {
        boolean ok = super.despachar(monto);
        if (ok && esToxico) {
            System.out.println("Aviso: " + getNombre() + " es toxico, entregar con cuidado.");
        }
        return ok;
    }

    public boolean isEsToxico() {
        return esToxico;
    }

    @Override
    public String toString() {
        return super.toString() + " - Aseo (Toxico: " + esToxico + ")";
    }
}