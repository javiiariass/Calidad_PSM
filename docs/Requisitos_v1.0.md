# Documento de Requisitos: Incremento 1 (v1.0)

**Proyecto:** Calidad_PSM (Juego del ahorcado en consola en Java)  
**Versión:** v1.0 (Incremento 1, modo individual contra el sistema)  
**Autor:** Javier Arias Fuentes  
**Fecha:** 6 de diciembre de 2026  

---

## 1. Objetivo de la versión v1.0

Implementar una aplicación Java ejecutable por consola que permita jugar una partida completa del juego del ahorcado contra el sistema, utilizando una palabra seleccionada de un conjunto predefinido.

---

## 2. Requisitos funcionales

Cada requisito funcional se corresponde directamente con una Issue de GitHub dentro del Milestone **E2 Entrega versión 1.0** (`Iteration 1`):

| ID        | Issue | Descripción del requisito                                                                                                                                                                 | Criterio de aceptación                                                                                                            |
| :-------- | :---: | :---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | :-------------------------------------------------------------------------------------------------------------------------------- |
| **RF-01** | `#2`  | **Selección y ocultación de palabra:** El sistema elige una palabra al azar de un conjunto predefinido y la muestra inicialmente mediante guiones que indican el número de letras.        | Al iniciar la partida se muestra un guion por cada letra de la palabra secreta sin revelar la palabra.                            |
| **RF-02** | `#3`  | **Introducción de letras y aciertos:** El dominio procesa las letras introducidas y revela las acertadas en todas las posiciones donde aparezcan (la lectura interactiva por consola se integra en `#5`). | Si la letra está en la palabra (una o varias veces), se actualiza el estado visible mostrando todas sus apariciones.              |
| **RF-03** | `#4`  | **Registro de errores y dibujo del ahorcado:** Si la letra no está en la palabra, se contabiliza un fallo hasta un máximo de 6 y `DibujoAhorcado` genera la fase progresiva correspondiente (la impresión en consola se integra en `#5`). | Cada fallo incrementa el contador (de 0 a 6) sin superarlo y se genera la fase correspondiente del dibujo.                        |
| **RF-04** | `#5`  | **Fin de partida e interfaz de consola:** Integración de la lectura/escritura en consola (`JuegoConsola` y `Calidad_PSM.main`) y fin automático al completar la palabra o alcanzar 6 fallos.             | El jugador puede jugar una partida completa por consola y recibe mensaje de victoria o de derrota (revelando la palabra secreta). |

---

## 3. Requisitos técnicos y restricciones

- **Lenguaje y ejecución:** Aplicación Java estándar (proyecto Maven en `Calidad_PSM`), ejecutable en consola sin interfaz gráfica ni frameworks externos.
- **Entrada de usuario:** Normalización básica de entradas (ignorar mayúsculas/minúsculas y validar que se introduce una letra válida).
- **Pruebas y validación en PR:** Incluir tests automatizados con Maven (`mvn test`) superando el umbral mínimo de cobertura y las revisiones de SonarCloud y CodeRabbit antes de integrar en `main`.
- **Alcance excluido en v1.0:** El modo competición de dos jugadores al mejor de 5 partidas y el control específico de letras repetidas sin consumo de intento quedan reservados para el **Incremento 2 (`v1.1`)**.
