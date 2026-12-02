package alineaciones_misma_jerarquia;

import java.util.ArrayList;
import java.util.List;

/**
 * Producto concreto para futbol. Cada linea admite hasta cinco
 * jugadores; las plazas que no se ocupan quedan a null.
 */
public class EquipoFutbol extends Equipo {

    private String portero;
    private final String[] defensas = new String[5];
    private final String[] centros = new String[5];
    private final String[] delanteros = new String[5];
    private final List<String> suplentes = new ArrayList<>();

    public EquipoFutbol() {
        super(11, 11);
    }

    public void setPortero(String jugador) {
        this.portero = jugador;
    }

    /**
     * @param posicion posicion en la linea, empezando en 1
     * @param jugador  nombre del jugador
     */
    public void setDefensa(int posicion, String jugador) {
        defensas[posicion - 1] = jugador;
    }

    /**
     * @param posicion posicion en la linea, empezando en 1
     * @param jugador  nombre del jugador
     */
    public void setCentro(int posicion, String jugador) {
        centros[posicion - 1] = jugador;
    }

    /**
     * @param posicion posicion en la linea, empezando en 1
     * @param jugador  nombre del jugador
     */
    public void setDelantero(int posicion, String jugador) {
        delanteros[posicion - 1] = jugador;
    }

    public void agregarSuplente(String jugador) {
        suplentes.add(jugador);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("El equipo titular es el siguiente:").append(System.lineSeparator());
        sb.append("portero - ").append(portero).append(System.lineSeparator());
        anadirLinea(sb, "defensa", defensas);
        anadirLinea(sb, "centro", centros);
        anadirLinea(sb, "delantero", delanteros);
        sb.append("El equipo suplente es el siguiente:").append(System.lineSeparator());
        sb.append(String.join("," + System.lineSeparator(), suplentes));
        return sb.toString();
    }

    private static void anadirLinea(StringBuilder sb, String demarcacion, String[] linea) {
        for (int i = 0; i < linea.length; i++) {
            sb.append(demarcacion).append(' ').append(i + 1).append(' ')
              .append(linea[i]).append(System.lineSeparator());
        }
    }
}
