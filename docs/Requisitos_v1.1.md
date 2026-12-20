# Documento de Requisitos: Incremento 2 (v1.1)

**Proyecto:** Calidad_PSM (Juego del ahorcado en consola en Java)  
**Versión:** v1.1 (Incremento 2, modo competición 2 jugadores al mejor de 5 y control de letras repetidas)  
**Autor:** Javier Arias Fuentes  
**Fecha:** 20 de diciembre de 2026  

---

## 1. Objetivo de la versión v1.1

Ampliar el juego del ahorcado de `v1.0` incorporando el control de letras repetidas sin consumo de intento y un modo de competición entre dos jugadores al mejor de cinco partidas con alternancia de roles y palabra oculta, manteniendo operativo el modo individual contra el sistema.

---

## 2. Requisitos funcionales

Cada requisito se corresponde con una Issue del Milestone **E3 Entrega V1.1 y mediciones** (`Iteration 2`):

| ID | Issue | Descripción del requisito | Criterio de aceptación |
| :--- | :---: | :--- | :--- |
| **RF-05** | #8 | **Control de letras repetidas:** Si el jugador introduce una letra ya probada anteriormente (acertada o fallada), no consume un intento adicional ni suma fallos y se informa por consola. | Repetir cualquier letra ya probada devuelve `REPETIDA`, mantiene intactos los fallos y el progreso, y muestra aviso al usuario. |
| **RF-06** | #6 | **Alternancia de roles y palabra oculta:** En el modo de dos jugadores se alternan los roles de retador y adivinador en cada ronda; el retador introduce una palabra válida sin que quede visible para el adversario. | Los roles alternan en cada ronda (rondas impares propone Jugador 1, pares propone Jugador 2) y la palabra se lee oculta con `Console.readPassword()` o mediante `Scanner` seguido de limpieza de terminal. |
| **RF-07** | #7 | **Reglas del juego y marcador al mejor de cinco:** Cada ronda mantiene las reglas de letras acertadas, repetidas y 6 fallos de `Partida`, acumulando puntos hasta que un jugador alcance 3 victorias (máximo 5 rondas). | El adivinador puntúa si gana la ronda y el retador si la pierde; la competición termina en cuanto un jugador llega a 3 puntos e informa del ganador. |
| **RF-08** | #9 | **Regresión de `v1.0`:** El menú inicial permite elegir entre el modo individual contra el sistema (`v1.0`) y el modo de dos jugadores (`v1.1`), conservando intactas las funcionalidades de `v1.0`. | La suite de pruebas de regresión sobre el modo individual supera todos los escenarios de `v1.0` sin defectos de regresión. |

---

## 3. Requisitos técnicos y restricciones

- **Compatibilidad hacia atrás:** Conservar el constructor `JuegoConsola(Scanner, PrintStream)` y `jugarPartida(Partida)` de `v1.0` para evitar rupturas.
- **Ocultación portable de la palabra:** Usar `System.console().readPassword()` en terminal interactiva y fallback a `Scanner` con limpieza de pantalla por secuencia ANSI (`\u001B[H\u001B[2J`) más saltos de línea de respaldo, evitando invocaciones dependientes del sistema operativo (`Runtime.exec`).
- **Calidad y pruebas:** Mantener TDD en ramas separadas por Issue, cobertura JaCoCo `>= 80%`, análisis limpio en SonarCloud y CodeRabbit y verificación manual en consola real.
- **Gestión de la entrega E3 (#10):** Registrar tiempos separando la fase `Test`, medir las LOC de `v1.1` (totales y delta respecto a `v1.0`), exportar el respaldo de Process Dashboard y generar el JSON oficial de E3 junto a la release `v1.1`.
