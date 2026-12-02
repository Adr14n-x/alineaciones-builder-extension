package alineaciones_misma_jerarquia;

/**
 * Builder concreto para baloncesto. La primera linea es el base, la
 * segunda los dos pivots y la tercera los dos aleros.
 */
public class AlineacionBaloncesto implements Alineacion {

    private final EquipoBaloncesto equipo;

    public AlineacionBaloncesto() {
        this.equipo = new EquipoBaloncesto();
    }

    @Override
    public void primeraLinea() {
        System.out.println("Base: jugador 1");
        equipo.setBase("Jugador 1");
    }

    @Override
    public void segundaLinea() {
        System.out.println("Pivot1: jugador 2. Pivot2: jugador 3");
        equipo.setPivot(1, "Jugador 2");
        equipo.setPivot(2, "Jugador 3");
    }

    @Override
    public void terceraLinea() {
        System.out.println("Alero1: jugador 4. Alero2: jugador 5");
        equipo.setAlero(1, "Jugador 4");
        equipo.setAlero(2, "Jugador 5");
    }

    @Override
    public void suplentes() {
        System.out.println("Suplentes baloncesto: base2, pivot2.1, pivot2.2, alero2.1, alero2.2");
        equipo.agregarSuplente("base2");
        equipo.agregarSuplente("pivot2.1");
        equipo.agregarSuplente("pivot2.2");
        equipo.agregarSuplente("alero2.1");
        equipo.agregarSuplente("alero2.2");
    }

    @Override
    public void portero() {
        System.out.println("Baloncesto no tiene portero");
    }

    @Override
    public Equipo generarEquipo() {
        System.out.println("Se ha generado ya el equipo de basket");
        return equipo;
    }
}
