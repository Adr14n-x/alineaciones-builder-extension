package alineaciones_misma_jerarquia;

import java.util.ArrayList;
import java.util.List;

/**
 * Producto concreto para baloncesto: un base, dos pivots y dos aleros
 * como titulares, y cinco suplentes.
 */
public class EquipoBaloncesto extends Equipo {

    private String base;
    private final String[] pivots = new String[2];
    private final String[] aleros = new String[2];
    private final List<String> suplentes = new ArrayList<>();

    public EquipoBaloncesto() {
        super(5, 5);
    }

    public void setBase(String jugador) {
        this.base = jugador;
    }

    /**
     * @param posicion posicion del pivot, empezando en 1
     * @param jugador  nombre del jugador
     */
    public void setPivot(int posicion, String jugador) {
        pivots[posicion - 1] = jugador;
    }

    /**
     * @param posicion posicion del alero, empezando en 1
     * @param jugador  nombre del jugador
     */
    public void setAlero(int posicion, String jugador) {
        aleros[posicion - 1] = jugador;
    }

    public void agregarSuplente(String jugador) {
        suplentes.add(jugador);
    }

    @Override
    public String toString() {
        String salto = System.lineSeparator();
        return "El equipo titular es el siguiente:" + salto
                + "base - " + base + salto
                + "pivot 1 - " + pivots[0] + salto
                + "pivot 2 - " + pivots[1] + salto
                + "alero 1 - " + aleros[0] + salto
                + "alero 2 - " + aleros[1] + salto
                + "El equipo suplente es el siguiente: " + String.join(", ", suplentes);
    }
}
