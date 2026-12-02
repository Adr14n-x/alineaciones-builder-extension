package alineaciones_misma_jerarquia;

/**
 * Producto del patron. Superclase comun de todos los equipos, que
 * conserva el numero de titulares y de suplentes.
 */
public class Equipo {

    public int num_titulares;
    public int num_suplentes;

    /**
     * @param numTitulares numero de jugadores titulares
     * @param numSuplentes numero de jugadores suplentes
     */
    public Equipo(int numTitulares, int numSuplentes) {
        this.num_titulares = numTitulares;
        this.num_suplentes = numSuplentes;
    }

    @Override
    public String toString() {
        return "Equipo con " + num_titulares + " titulares y " + num_suplentes + " suplentes";
    }
}
