package alineaciones_misma_jerarquia;

/**
 * Builder del patron. Declara los pasos con los que se construye
 * cualquier alineacion y el metodo que devuelve el equipo resultante.
 */
public interface Alineacion {

    /** Construye la primera linea de la alineacion. */
    public void primeraLinea();

    /** Construye la segunda linea de la alineacion. */
    public void segundaLinea();

    /** Construye la tercera linea de la alineacion. */
    public void terceraLinea();

    /** Construye la lista de suplentes. */
    public void suplentes();

    /** Asigna el portero, si el deporte lo tiene. */
    public void portero();

    /**
     * Devuelve el equipo construido con los pasos anteriores.
     *
     * @return equipo resultante
     */
    public Equipo generarEquipo();
}
