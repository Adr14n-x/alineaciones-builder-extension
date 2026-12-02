package alineaciones_misma_jerarquia;

/**
 * Producto concreto para League of Legends: cinco titulares, uno por
 * cada rol, y sin suplentes.
 */
public class EquipoLol extends Equipo {

    private String top;
    private String jungla;
    private String mid;
    private String adc;
    private String support;

    public EquipoLol() {
        super(5, 0);
    }

    public void setTop(String jugador) {
        this.top = jugador;
    }

    public void setJungla(String jugador) {
        this.jungla = jugador;
    }

    public void setMid(String jugador) {
        this.mid = jugador;
    }

    public void setAdc(String jugador) {
        this.adc = jugador;
    }

    public void setSupport(String jugador) {
        this.support = jugador;
    }

    @Override
    public String toString() {
        String salto = System.lineSeparator();
        return "Equipo:" + salto
                + "jungla - " + jungla + salto
                + "mid - " + mid + salto
                + "adc - " + adc + salto
                + "support - " + support + salto
                + "top - " + top;
    }
}
