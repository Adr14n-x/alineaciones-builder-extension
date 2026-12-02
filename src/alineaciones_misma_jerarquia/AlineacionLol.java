package alineaciones_misma_jerarquia;

/**
 * Builder concreto para League of Legends. La primera linea es el top,
 * la segunda el mid y el jungla, y la tercera los dos jugadores de bot.
 */
public class AlineacionLol implements Alineacion {

    private final EquipoLol equipo;

    public AlineacionLol() {
        this.equipo = new EquipoLol();
    }

    @Override
    public void primeraLinea() {
        System.out.println("Top: jugador 1");
        equipo.setTop("Jugador 1");
    }

    @Override
    public void segundaLinea() {
        System.out.println("Mid: jugador 2. Jungla: jugador 5");
        equipo.setMid("Jugador 2");
        equipo.setJungla("Jugador 5");
    }

    @Override
    public void terceraLinea() {
        System.out.println("Bot1: jugador 3. Bot2: jugador 4");
        equipo.setAdc("Jugador 3");
        equipo.setSupport("Jugador 4");
    }

    @Override
    public void suplentes() {
        System.out.println("Lol no tiene suplentes");
    }

    @Override
    public void portero() {
        System.out.println("Lol no tiene portero");
    }

    @Override
    public Equipo generarEquipo() {
        System.out.println("Se ha generado ya el equipo de Lol");
        return equipo;
    }
}
