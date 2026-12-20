# Diseño técnico: Incremento 2 (v1.1)

**Proyecto:** Calidad_PSM (Juego del ahorcado en consola en Java)  
**Paquete base:** `calidadsa.calidad_psm`  
**Autor:** Javier Arias Fuentes  
**Fecha:** 20 de diciembre de 2026  

---

## 1. Enfoque de diseño

Se amplía la arquitectura de `v1.0` manteniendo separada la lógica de dominio de la consola:

- `ResultadoIntento`: incorpora `REPETIDA` para distinguir letras ya probadas de aciertos, fallos y entradas inválidas.
- `Partida`: registra en un `Set<Character>` ordenado (`LinkedHashSet`) las letras válidas ya probadas para no volver a consumir intento si se repiten y exponerlas en consola mediante `getLetrasProbadas()`.
- `Competicion`: nueva clase de dominio que gestiona el modo de dos jugadores al mejor de 5 partidas (`VICTORIAS_PARA_GANAR = 3`, `MAX_PARTIDAS = 5`), alternando los roles de retador y adivinador en cada ronda y acumulando el marcador hasta determinar un ganador.
- `JuegoConsola`: mantiene intacto `jugarPartida(Partida)` y su constructor de dos argumentos de `v1.0`. Añade un constructor con `Supplier<String> lectorPalabraOculta` y `Runnable limpiadorPantalla` y el método fábrica `conLectores(...)` para distinguir la lectura real sin eco (`Console.readPassword()` junto con `Console.readLine()`) del modo de respaldo con `Scanner` (que avisa al adivinador antes de escribir y limpia la terminal tras pulsar Enter), además de `leerPalabraSecreta(String)`, `jugarCompeticion(Competicion)` y `ejecutarMenu(BancoPalabras)`.
- `Calidad_PSM`: detecta `System.console()` para usar una única abstracción de entrada sin mezclar lectores (solo `Console` con `readLine()`/`readPassword()` cuando existe terminal interactiva, o solo `Scanner` en entornos sin consola) y lanza `ejecutarMenu(BancoPalabras)` para elegir entre 1 jugador (`v1.0`) y 2 jugadores (`v1.1`).

---

## 2. Diagrama de clases (v1.1)

```mermaid
classDiagram
    class Calidad_PSM {
        +main(String[] args)$ void
        -leerPassword(Console consola)$ String
    }

    class JuegoConsola {
        -Supplier~String~ lectorLineas
        -PrintStream salida
        -Supplier~String~ lectorPalabraOculta
        -Runnable limpiadorPantalla
        +JuegoConsola(Scanner entrada, PrintStream salida)
        +JuegoConsola(Scanner entrada, PrintStream salida, Supplier~String~ lectorPalabraOculta, Runnable limpiadorPantalla)
        +conLectores(Supplier~String~ lectorLineas, PrintStream salida, Supplier~String~ lectorPalabraOculta, Runnable limpiadorPantalla)$ JuegoConsola
        +ejecutarMenu(BancoPalabras banco) void
        +jugarPartida(Partida partida) EstadoPartida
        +jugarCompeticion(Competicion competicion) String
        +leerPalabraSecreta(String retador) String
        -leerLetra() Character
        -procesarResultado(ResultadoIntento resultado) void
        -mostrarEstado(Partida partida) void
        -mostrarResultadoFinal(Partida partida) void
        -limpiarConsola(PrintStream salida)$ void
    }

    class Competicion {
        +int MAX_PARTIDAS$
        +int VICTORIAS_PARA_GANAR$
        -String jugador1
        -String jugador2
        -int puntosJugador1
        -int puntosJugador2
        -int rondaActual
        +Competicion()
        +Competicion(String jugador1, String jugador2)
        +getJugador1() String
        +getJugador2() String
        +getJugadorRetador() String
        +getJugadorAdivinador() String
        +getNumeroRonda() int
        +getPartidasJugadas() int
        +getPuntosJugador1() int
        +getPuntosJugador2() int
        ~avanzarRonda() void
        +registrarResultadoPartida(EstadoPartida resultado) void
        +estaTerminada() boolean
        +getGanador() String
    }

    class BancoPalabras {
        -List~String~ palabras
        -Random random
        +BancoPalabras()
        +BancoPalabras(List~String~ palabras, Random random)
        +seleccionarPalabra() String
    }

    class Partida {
        +int MAX_INTENTOS$
        -String palabraSecreta
        -char[] progreso
        -Set~Character~ letrasProbadas
        -int intentosFallidos
        -EstadoPartida estado
        +Partida(String palabraSecreta)
        +probarLetra(char letra) ResultadoIntento
        +getPalabraOculta() String
        +getPalabraSecreta() String
        +getLetrasProbadas() Set~Character~
        +getIntentosFallidos() int
        +getIntentosRestantes() int
        +getEstado() EstadoPartida
        +estaTerminada() boolean
    }

    class DibujoAhorcado {
        -String[] ETAPAS$
        +obtenerDibujo(int intentosFallidos)$ String
    }

    class EstadoPartida {
        <<enumeration>>
        EN_CURSO
        GANADA
        PERDIDA
    }

    class ResultadoIntento {
        <<enumeration>>
        ACIERTO
        FALLO
        REPETIDA
        ENTRADA_INVALIDA
    }

    Calidad_PSM ..> JuegoConsola : crea con consola o fallback
    Calidad_PSM ..> BancoPalabras : pasa al menú
    JuegoConsola ..> BancoPalabras : usa en modo 1P
    JuegoConsola ..> Competicion : gestiona modo 2P
    JuegoConsola ..> Partida : ejecuta cada partida
    JuegoConsola ..> DibujoAhorcado : consulta dibujo
    Competicion ..> EstadoPartida : evalúa resultado de ronda
    Partida --> EstadoPartida : estado actual
    Partida ..> ResultadoIntento : devuelve
```

---

## 3. Flujo del menú y competición 2 jugadores

```mermaid
flowchart TD
    A["Inicio aplicación"] --> B["Mostrar menú de modo"]
    B --> C{"Opción elegida"}
    C -- "1 (Un jugador)" --> D["BancoPalabras selecciona palabra"]
    D --> E["JuegoConsola.jugarPartida(Partida)"]
    E --> Z["Fin"]
    C -- "2 (Dos jugadores)" --> F["Crear Competicion al mejor de 5"]
    F --> G["Mostrar ronda, marcador y roles"]
    G --> H["Retador introduce palabra oculta"]
    H --> I{"Console disponible?"}
    I -- "Sí" --> J["Console.readPassword()"]
    I -- "No" --> K["Avisar al adivinador, leer con Scanner y limpiar pantalla"]
    J --> L["Validar palabra con Partida"]
    K --> L
    L --> M["Adivinador juega Partida reutilizando reglas v1.0 + #8"]
    M --> N["Competicion.registrarResultadoPartida(estado)"]
    N --> O{"Algún jugador llegó a 3 puntos?"}
    O -- "No" --> G
    O -- "Sí" --> P["Mostrar marcador final y ganador"]
    P --> Z
```

---

## 4. Trazabilidad con las Issues de v1.1 y pruebas

| Issue | Requisito | Clases / métodos implicados | Pruebas previstas (JUnit 5) |
| :---: | :--- | :--- | :--- |
| #8 | Evitar que repetir una letra ya introducida consuma intento | `ResultadoIntento.REPETIDA`, `Partida.probarLetra(char)`, `Partida.getLetrasProbadas()`, `JuegoConsola.procesarResultado(ResultadoIntento)`, `JuegoConsola.mostrarEstado(Partida)` | Repetición de letra acertada y de letra fallada (minúscula/mayúscula/`Ñ`), sin aumentar fallos ni cambiar estado, listado de letras probadas y mensaje en consola. |
| #6 | Alternancia de roles entre rondas y entrada de palabra oculta (sin eco con `Console` o respaldo con aviso y limpieza) | `Competicion` (jugadores, ronda actual, `getJugadorRetador()`, `getJugadorAdivinador()`, `avanzarRonda()`), `JuegoConsola` (constructor con `Supplier<String>` y `Runnable`, `leerPalabraSecreta(String)`, `limpiarConsola(PrintStream)`) | Alternancia de roles en rondas 1 a 5, validación de nombres, lectura sin eco con `Supplier` simulando `Console`, respaldo con `Scanner` + aviso previo y verificación de limpieza de pantalla, reintento ante palabra inválida y EOF. |
| #7 | Mantener reglas de partida y acumular marcador al mejor de cinco hasta determinar ganador | `Competicion.registrarResultadoPartida(EstadoPartida)`, `getPuntosJugador1()`, `getPuntosJugador2()`, `getPartidasJugadas()`, `estaTerminada()`, `getGanador()`, `JuegoConsola.conLectores(...)`, `JuegoConsola.jugarCompeticion(Competicion)`, `JuegoConsola.ejecutarMenu(BancoPalabras)`, `Calidad_PSM.main()` | Marcadores `3-0`, `3-1` y `3-2` con puntos para adivinador y retador, bloqueo tras finalizar, validación de argumentos inválidos, competición completa en consola, sesión sin `Scanner` con `conLectores(...)`, menú opciones `1`/`2`/inválida/EOF y `SmokeTest` sobre `main`. |
| #9 | Regresión de funcionalidades de `v1.0` (excluyendo los dos casos de letras repetidas modificados por #8) | `RegresionV1Test` sobre menú opción `1`, `BancoPalabras`, `Partida`, `DibujoAhorcado` y `JuegoConsola` | Comprobación completa del modo 1 jugador tras integrar `v1.1` (selección de palabra, aciertos múltiples, `Ñ`, dibujo 0..6, victoria, derrota y entradas inválidas, respetando la nueva regla `REPETIDA` de #8) más ejecución real en consola. |
