package alineaciones_misma_jerarquia;

/**
 * Programa principal proporcionado en el enunciado, ampliado con el
 * bloque de baloncesto que se indica para la extension del sistema.
 */
public class GenerarEquipos {

    public static void main(String[] args)
    {
        AlineacionBaloncesto listaBasket = new AlineacionBaloncesto();
        AlineacionLol roasterLol = new AlineacionLol();
        AlineacionFutbol listaFutbol = new AlineacionFutbol();

        Entrenador misterBasket = new Entrenador(listaBasket);
        System.out.println(
                "\n\n===========> Diseñando equipo de baloncesto <===============");
        Equipo el = misterBasket.decideAlineacion();
        System.out.println(
                "\n\n================> Equipo de baloncesto <====================");
        System.out.println(el.toString());

        Entrenador coachLol = new Entrenador(roasterLol);
        System.out.println(
                "\n\n===============> Diseñando equipo de lol <==================");
        Equipo eb = coachLol.decideAlineacion();
        System.out.println(
                "\n\n================> Equipo de lol <===========================");
        System.out.println(eb.toString());

        Entrenador misterFutbol = new Entrenador(listaFutbol);
        System.out.println(
                "\n\n==============> Diseñando equipo de fútbol <================");
        Equipo ef = misterFutbol.decideAlineacion();
        System.out.println(
                "\n\n==============> Equipo de fútbol <==========================");
        System.out.println(ef.toString());
    }
}
