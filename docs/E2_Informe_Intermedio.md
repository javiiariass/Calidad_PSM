# Informe Intermedio: Incremento 1 (v1.0)

**Asignatura:** Calidad, Medición y Estimación de Productos y Procesos Software (CMEPPS), 2026/2027  
**Alumno:** Javier Arias Fuentes  
**Entregable:** E2 (Release `v1.0`, respaldo PSP0.1 y análisis intermedio)  
**Repositorio:** [https://github.com/javiiariass/Calidad_PSM](https://github.com/javiiariass/Calidad_PSM)  
**Respaldo Process Dashboard:** `resources/pdash-Javi_Arias-2026-12-14.zip`  
**Fecha:** 15 de diciembre de 2026  

---

## 1. Alcance entregado (v1.0)

Versión básica en consola del juego del ahorcado contra el sistema en Java 21 con Maven ([Requisitos_v1.0.md](Requisitos_v1.0.md) y [Diseno_v1.0.md](Diseno_v1.0.md)):

- Selección de palabra predefinida y guiones (#2), introducción y revelado de letras (#3), registro de hasta 6 fallos con dibujo progresivo (#4) y fin de partida por consola (#5).
- CI en Pull Requests con JUnit 5, cobertura JaCoCo (`>= 80%`), SonarCloud y CodeRabbit (#13), más CD automático al etiquetar `v*` (#21).

---

## 2. Esfuerzo previsto, real y distribución por fases

| Fase PSP0.1 | Planificado (min) | % Plan | Real (min) | % Real | Diferencia (min) |
| :--- | :---: | :---: | :---: | :---: | :---: |
| `Planning` | 16 | 6,67% | 96 | 25,07% | +80 |
| `Design` | 80 | 33,33% | 130 | 33,94% | +50 |
| `Code` | 80 | 33,33% | 117 | 30,55% | +37 |
| `Compile` | 8 | 3,33% | 5 | 1,31% | -3 |
| `Test` | 40 | 16,67% | 5 | 1,31% | -35 |
| `Postmortem` | 16 | 6,67% | 30 | 7,83% | +14 |
| **Total** | **240 (4h 00m)** | **100%** | **383 (6h 23m)** | **100%** | **+143 (+2h 23m)** |

- **Error porcentual firmado de estimación:** `+59,58%` (subestimación).
- **Productividad física (solo referencia):** `39,01 LOC/h` (`249 LOC / 6,38 h`).

La mayor desviación viene de concentrar el `59,01%` del tiempo en `Planning` y `Design` por la puesta en marcha única de la infraestructura (GitHub, Process Dashboard, Plan E1, diseño y CI/CD con guardarraíles para IA), algo que no se repetirá en `v1.1`. Por otro lado, `Test` queda muy bajo porque con TDD la mayor parte de la escritura y ejecución de pruebas se cronometró dentro de `Code`.

---

## 3. Defectos y calidad

| # | Tipo | Inyectado | Eliminado | Arreglo (min) | Descripción |
| :---: | :--- | :--- | :--- | :---: | :--- |
| 1 | `Checking` | `Design` | `Design` | 2,0 | `SmokeTest` solo validaba el paquete en vez de invocar `main()` (PR #15). |
| 2 | `Documentation` | `Design` | `Code` | 5,0 | `JuegoConsola.leerLetra()` figuraba en #3 en vez de #5 en diseño/requisitos (PR #17). |
| 3 | `Function` | `Code` | `Code` | 4,4 | Al llegar a 6 fallos en `Partida` se bloqueaban intentos pero `estado` seguía en `EN_CURSO` en vez de `PERDIDA` (PR #18). |

- **Total:** `3` defectos (`11,4 min` de arreglo = `2,98%` del esfuerzo; `Failure COQ` PSP `2,61%`; densidad **`1,20` defectos / 100 LOC**). Todos fueron detectados por CodeRabbit antes de entrar en `main`.
- **Verificación:** `29/29` tests JUnit 5 superados, **100% de cobertura de líneas** en las 6 clases verificadas por JaCoCo y partida real comprobada en consola con `./mvnw exec:java`.

---

## 4. Tamaño y estructura (`v1.0`)

Medido con el contador de LOC integrado en Process Dashboard sobre `src/main/java`:

| Archivo (`src/main/java/calidadsa/calidad_psm/`) | Tipo | LOC | Constructores / métodos |
| :--- | :--- | :---: | :---: |
| `BancoPalabras.java` | Clase | 38 | 3 |
| `Calidad_PSM.java` | Clase | 11 | 1 |
| `DibujoAhorcado.java` | Clase | 74 | 2 |
| `EstadoPartida.java` | Enum | 5 | 0 |
| `JuegoConsola.java` | Clase | 49 | 6 |
| `Partida.java` | Clase | 67 | 12 |
| `ResultadoIntento.java` | Enum | 5 | 0 |
| **Total (`src/main/java`)** | **7 (5 clases, 2 enums)** | **249** | **24 (19 mét., 5 const.)** |

- **Tamaño estimado vs. real:** `500` LOC estimadas frente a `249` LOC reales (error firmado `-50,20%`).
- **Tests (`src/test/java`, fuera del tamaño oficial de E1):** `284` LOC en 5 archivos (`533` LOC totales escritas, ratio tests/producción `1,14:1`).

---

## 5. Progreso en GitHub

| Issue | Rama / PR | Commits | Primer commit (CET) | Merge en `main` (CET) | Estado |
| :---: | :--- | :---: | :---: | :---: | :---: |
| #13 | `ci/13-tests-jacoco-sonarcloud` (PR #15) | 10 | 14 dic. 17:18 | 14 dic. 19:57 | Cerrada |
| #2 | `feat/2-seleccion-palabra` (PR #16) | 3 | 14 dic. 20:18 | 14 dic. 20:58 | Cerrada |
| #3 | `feat/3-introduccion-letras` (PR #17) | 4 | 14 dic. 21:01 | 14 dic. 21:35 | Cerrada |
| #4 | `feat/4-errores-dibujo-ahorcado` (PR #18) | 6 | 14 dic. 21:37 | 14 dic. 21:58 | Cerrada |
| #5 | `feat/5-fin-partida-consola` (PR #19) | 2 | 14 dic. 22:01 | 14 dic. 22:21 | Cerrada |
| #21 | `ci/release-automation` (PR #23) | 3 | 14 dic. 23:06 | 15 dic. 00:16 | Cerrada |
| #20 | `docs/20-informe-intermedio-v1` | En curso | 14 dic. 23:27 | Pendiente de merge | En curso |

---

## 6. Hipótesis de mejora para el Incremento 2 (`v1.1`)

En `v1.0` la falta de histórico provocó desviaciones altas en estimación (`+59,58%` en esfuerzo y `-50,20%` en tamaño), `Test` quedó infrarrepresentado al incluir TDD dentro de `Code`, y los 3 defectos se detectaron ya en revisión de PR.

**Acciones a aplicar en `v1.1`:**
1. **Calibrar estimaciones con el histórico real de `v1.0`:** estimar las LOC añadidas/modificadas tomando `249` LOC como referencia y ajustar el tiempo ya sin coste de arranque de CI/CD.
2. **Medir aparte la fase `Test`:** cambiar el cronómetro a `Test` al escribir/ejecutar los tests de `v1.1` y la regresión de `v1.0` (#9).
3. **Checklist breve antes de abrir cada PR:** comprobar alineación entre diseño/requisitos y la Issue activa, verificar todas las transiciones de estado en tests y pasar la regresión de `v1.0` antes del push.

**Criterios de validación en E3/E4:** reducir el error absoluto de estimación de esfuerzo y tamaño a `<= 25%`, bajar los defectos detectados tardíamente en PR respecto a `v1.0` (`< 3` defectos / menor densidad que `1,20` por 100 LOC) y mantener `0` defectos de regresión.
