package alineaciones_misma_jerarquia;

/**
 * Builder concreto para futbol. Va completando un EquipoFutbol en cada
 * paso: defensas en la primera linea, centros en la segunda y
 * delanteros en la tercera.
 */
public class AlineacionFutbol implements Alineacion {

    private final EquipoFutbol equipo;

    public AlineacionFutbol() {
        this.equipo = new EquipoFutbol();
    }

    @Override
    public void primeraLinea() {
        System.out.println("Línea de defensas");
        equipo.setDefensa(1, "Jugador 1");
        equipo.setDefensa(2, "Jugador 2");
        equipo.setDefensa(3, "Jugador 3");
        equipo.setDefensa(4, "Jugador 4");
    }

    @Override
    public void segundaLinea() {
        System.out.println("Línea de centros");
        equipo.setCentro(1, "Jugador 5");
        equipo.setCentro(2, "Jugador 6");
        equipo.setCentro(3, "Jugador 7");
    }

    @Override
    public void terceraLinea() {
        System.out.println("Línea de delanteros");
        equipo.setDelantero(1, "Jugador 8");
        equipo.setDelantero(2, "Jugador 9");
        equipo.setDelantero(3, "Jugador 10");
    }

    @Override
    public void suplentes() {
        System.out.println("Suplentes futbol: portero2, jugadores 11-20");
        equipo.agregarSuplente("portero2");
        equipo.agregarSuplente("jugador11");
        equipo.agregarSuplente("jugador12");
        equipo.agregarSuplente("jugador13");
        equipo.agregarSuplente("jugador14");
        equipo.agregarSuplente("jugador15");
        equipo.agregarSuplente("jugador16");
        equipo.agregarSuplente("jugador17");
        equipo.agregarSuplente("jugador18");
        equipo.agregarSuplente("jugador19");
        equipo.agregarSuplente("jugador20");
    }

    @Override
    public void portero() {
        System.out.println("Portero");
        equipo.setPortero("Portero 1");
    }

    @Override
    public Equipo generarEquipo() {
        System.out.println("Se ha generado ya el equipo de fútbol");
        return equipo;
    }
}
