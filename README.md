# Actividad 1 - Patrones de creación: extensión con baloncesto

Ampliación del sistema de alineaciones construido con el patrón Builder. Se añade el deporte baloncesto sin modificar ninguna clase del sistema inicial; solo se amplía el programa principal con el bloque de prueba del enunciado.

| Papel en el patrón | Clase |
|---|---|
| Builder | `Alineacion` |
| Builder concreto | `AlineacionFutbol`, `AlineacionLol`, `AlineacionBaloncesto` (nuevo) |
| Director | `Entrenador` |
| Producto | `Equipo`, `EquipoFutbol`, `EquipoLol`, `EquipoBaloncesto` (nuevo) |
| Cliente | `GenerarEquipos` |

## Ejecución

Abrir la carpeta en VS Code con la extensión *Extension Pack for Java* y ejecutar `GenerarEquipos`. Desde consola:

```
javac -encoding UTF-8 -d bin src/alineaciones_misma_jerarquia/*.java
java -cp bin alineaciones_misma_jerarquia.GenerarEquipos
```

## Diagrama de clases

```mermaid
classDiagram
    direction TB

    class Alineacion {
        <<interface>>
        +primeraLinea() void
        +segundaLinea() void
        +terceraLinea() void
        +suplentes() void
        +portero() void
        +generarEquipo() Equipo
    }

    class AlineacionFutbol {
        +AlineacionFutbol()
        +primeraLinea() void
        +segundaLinea() void
        +terceraLinea() void
        +suplentes() void
        +portero() void
        +generarEquipo() Equipo
    }

    class AlineacionLol {
        +AlineacionLol()
        +primeraLinea() void
        +segundaLinea() void
        +terceraLinea() void
        +suplentes() void
        +portero() void
        +generarEquipo() Equipo
    }

    class AlineacionBaloncesto {
        +AlineacionBaloncesto()
        +primeraLinea() void
        +segundaLinea() void
        +terceraLinea() void
        +suplentes() void
        +portero() void
        +generarEquipo() Equipo
    }

    class Entrenador {
        +Entrenador(alineacion : Alineacion)
        +decideAlineacion() Equipo
    }

    class Equipo {
        +num_titulares : int
        +num_suplentes : int
        +Equipo(numTitulares : int, numSuplentes : int)
        +toString() String
    }

    class EquipoFutbol {
        -portero : String
        -defensas : String[5]
        -centros : String[5]
        -delanteros : String[5]
        -suplentes : List~String~
        +EquipoFutbol()
        +setPortero(jugador : String) void
        +setDefensa(posicion : int, jugador : String) void
        +setCentro(posicion : int, jugador : String) void
        +setDelantero(posicion : int, jugador : String) void
        +agregarSuplente(jugador : String) void
        +toString() String
        -anadirLinea(sb : StringBuilder, demarcacion : String, linea : String[])$ void
    }

    class EquipoLol {
        -top : String
        -jungla : String
        -mid : String
        -adc : String
        -support : String
        +EquipoLol()
        +setTop(jugador : String) void
        +setJungla(jugador : String) void
        +setMid(jugador : String) void
        +setAdc(jugador : String) void
        +setSupport(jugador : String) void
        +toString() String
    }

    class EquipoBaloncesto {
        -base : String
        -pivots : String[2]
        -aleros : String[2]
        -suplentes : List~String~
        +EquipoBaloncesto()
        +setBase(jugador : String) void
        +setPivot(posicion : int, jugador : String) void
        +setAlero(posicion : int, jugador : String) void
        +agregarSuplente(jugador : String) void
        +toString() String
    }

    class GenerarEquipos {
        +main(args : String[])$ void
    }

    Alineacion <|.. AlineacionFutbol
    Alineacion <|.. AlineacionLol
    Alineacion <|.. AlineacionBaloncesto
    Entrenador o--> "1" Alineacion : -alineacion
    Equipo <|-- EquipoFutbol
    Equipo <|-- EquipoLol
    Equipo <|-- EquipoBaloncesto
    AlineacionFutbol --> "1" EquipoFutbol : -equipo
    AlineacionLol --> "1" EquipoLol : -equipo
    AlineacionBaloncesto --> "1" EquipoBaloncesto : -equipo
    Alineacion ..> Equipo : «use»
    Entrenador ..> Equipo : «use»
    GenerarEquipos ..> Entrenador : «create»
    GenerarEquipos ..> Equipo : «use»
    GenerarEquipos ..> AlineacionFutbol : «create»
    GenerarEquipos ..> AlineacionLol : «create»
    GenerarEquipos ..> AlineacionBaloncesto : «create»

    note for Alineacion "Builder"
    note for AlineacionFutbol "ConcreteBuilder"
    note for AlineacionLol "ConcreteBuilder"
    note for AlineacionBaloncesto "ConcreteBuilder (nuevo)"
    note for EquipoBaloncesto "ConcreteProduct (nuevo)"
    note for Entrenador "Director: invoca los pasos en orden"
    note for Equipo "Product"
    note for GenerarEquipos "Cliente"

    style AlineacionBaloncesto fill:#ffe0b2,stroke:#e65100,stroke-width:3px
    style EquipoBaloncesto fill:#ffe0b2,stroke:#e65100,stroke-width:3px
```
