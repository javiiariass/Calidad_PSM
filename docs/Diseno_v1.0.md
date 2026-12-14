# Diseño técnico: Incremento 1 (v1.0)

**Proyecto:** Calidad_PSM (Juego del ahorcado en consola en Java)  
**Paquete base:** `calidadsa.calidad_psm`  
**Autor:** Javier Arias Fuentes  
**Fecha:** 14 de diciembre de 2026  

---

## 1. Enfoque de diseño

Se separa la lógica del juego de la entrada/salida por consola para facilitar las pruebas unitarias con JUnit 5, alcanzar una cobertura alta en CI/CD y poder añadir el modo de dos jugadores en `v1.1` sin romper el código de `v1.0`.

- `BancoPalabras`: almacena el conjunto predefinido de palabras (en mayúsculas sin tildes, aceptando `Ñ`) y selecciona una al azar.
- `Partida`: mantiene el estado de una partida (palabra secreta, progreso con guiones, fallos y resultado) sin depender de la consola. En `v1.0`, repetir una letra fallada vuelve a consumir intento (el control de letras repetidas corresponde a la Issue `#8` de `v1.1`).
- `DibujoAhorcado`: devuelve la representación ASCII progresiva del ahorcado según el número de fallos (`0` a `6`).
- `JuegoConsola`: gestiona el bucle interactivo sobre una `Partida` recibida (o creada con `BancoPalabras`), leyendo de `Scanner` y escribiendo en `PrintStream` (inyectables en tests). Recibir `Partida` permite reutilizar el mismo bucle en `v1.1` para el modo 2 jugadores.
- `Calidad_PSM`: punto de entrada `main` que arranca una partida contra el sistema.

---

## 2. Diagrama de clases

```mermaid
classDiagram
    class Calidad_PSM {
        +main(String[] args)$ void
    }

    class JuegoConsola {
        -Scanner entrada
        -PrintStream salida
        +JuegoConsola(Scanner entrada, PrintStream salida)
        +jugarPartida(Partida partida) EstadoPartida
        -leerLetra() Character
        -mostrarEstado(Partida partida) void
        -mostrarResultadoFinal(Partida partida) void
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
        -int intentosFallidos
        -EstadoPartida estado
        +Partida(String palabraSecreta)
        +probarLetra(char letra) ResultadoIntento
        +getPalabraOculta() String
        +getPalabraSecreta() String
        +getIntentosFallidos() int
        +getIntentosRestantes() int
        +getEstado() EstadoPartida
        +estaTerminada() boolean
        -estaPalabraCompleta() boolean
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
        ENTRADA_INVALIDA
    }

    Calidad_PSM ..> JuegoConsola : crea y ejecuta
    Calidad_PSM ..> BancoPalabras : selecciona palabra
    Calidad_PSM ..> Partida : crea con palabra
    JuegoConsola ..> Partida : gestiona bucle
    JuegoConsola ..> DibujoAhorcado : consulta dibujo
    Partida --> EstadoPartida : estado actual
    Partida ..> ResultadoIntento : devuelve
```

---

## 3. Flujo de una partida

```mermaid
flowchart TD
    A["Inicio de partida"] --> B["BancoPalabras selecciona palabra"]
    B --> C["Crear Partida con guiones y 0 fallos"]
    C --> D["Mostrar dibujo, palabra oculta e intentos"]
    D --> E["Leer entrada del jugador"]
    E --> F{"Letra válida?"}
    F -- "No" --> G["Avisar entrada inválida"]
    G --> D
    F -- "Sí" --> H["Partida.probarLetra(letra)"]
    H --> I{"Está en la palabra?"}
    I -- "Sí" --> J["Revelar letra en todas sus posiciones"]
    I -- "No" --> K["Incrementar intentosFallidos"]
    J --> L{"Palabra completa?"}
    K --> M{"intentosFallidos == 6?"}
    L -- "Sí" --> N["Estado = GANADA"]
    L -- "No" --> D
    M -- "Sí" --> O["Estado = PERDIDA"]
    M -- "No" --> D
    N --> P["Mostrar victoria y fin"]
    O --> Q["Mostrar ahorcado, palabra secreta y derrota"]
```

---

## 4. Trazabilidad con las Issues de v1.0 y pruebas

| Issue | Requisito | Clases / métodos implicados | Pruebas previstas (JUnit 5) |
| :---: | :--- | :--- | :--- |
| `#2` | Selección de palabra y representación con guiones | `BancoPalabras.seleccionarPalabra()`, `Partida(String)`, `Partida.getPalabraOculta()` | Selección válida con `Random` fijo, palabra inicial todo guiones, validación de palabra vacía/nula. |
| `#3` | Introducción de letras y mostrar acertadas en todas sus posiciones (lógica de dominio) | `Partida.probarLetra(char)`, `ResultadoIntento` | Acierto en una posición, acierto múltiple (letra repetida en la palabra), mayúsculas/minúsculas, `Ñ` y entrada inválida. |
| `#4` | Registro de errores y dibujo progresivo hasta 6 fallos | `Partida.probarLetra(char)`, `Partida.getIntentosFallidos()`, `DibujoAhorcado.obtenerDibujo(int)` | Incremento de fallos, límites `0` a `6` en `DibujoAhorcado` y control de índice fuera de rango. |
| `#5` | Fin de partida e integración completa en consola | `Partida.getEstado()`, `Partida.estaTerminada()`, `JuegoConsola` (`leerLetra()`, `jugarPartida(Partida)`), `Calidad_PSM.main()` | Victoria al completar la palabra, derrota al llegar a 6 fallos, no aceptar intentos tras terminar y flujo completo de consola simulando `Scanner`/`PrintStream`. |
