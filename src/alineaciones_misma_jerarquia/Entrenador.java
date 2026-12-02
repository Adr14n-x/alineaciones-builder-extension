package alineaciones_misma_jerarquia;

/**
 * Director del patron. Conoce el orden en que deben construirse las
 * partes de una alineacion, pero no los detalles de cada deporte.
 */
public class Entrenador {

    private final Alineacion alineacion;

    /**
     * @param alineacion builder concreto con el que trabajara el entrenador
     */
    public Entrenador(Alineacion alineacion) {
        this.alineacion = alineacion;
    }

    /**
     * Ejecuta los pasos de construccion en orden y recupera el equipo.
     *
     * @return equipo construido por el builder recibido
     */
    public Equipo decideAlineacion() {
        alineacion.primeraLinea();
        alineacion.segundaLinea();
        alineacion.terceraLinea();
        alineacion.suplentes();
        alineacion.portero();
        return alineacion.generarEquipo();
    }
}
