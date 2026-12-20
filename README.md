## Proyecto asociado al repo

Pulsa [Aquí](https://github.com/users/javiiariass/projects/4)

<div align="center">
  
## Info proyecto 
| [![Quality gate status](https://sonarcloud.io/api/project_badges/measure?project=javiiariass_Calidad_PSM&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=javiiariass_Calidad_PSM)  | [![Coverage](https://sonarcloud.io/api/project_badges/measure?project=javiiariass_Calidad_PSM&metric=coverage)](https://sonarcloud.io/summary/new_code?id=javiiariass_Calidad_PSM) |
|-|-|
|[![Lines of code](https://sonarcloud.io/api/project_badges/measure?project=javiiariass_Calidad_PSM&metric=ncloc)](https://sonarcloud.io/summary/new_code?id=javiiariass_Calidad_PSM)|[![Reliability Rating](https://sonarcloud.io/api/project_badges/measure?project=javiiariass_Calidad_PSM&metric=reliability_rating)](https://sonarcloud.io/summary/new_code?id=javiiariass_Calidad_PSM)|
|[![Technical Debt](https://sonarcloud.io/api/project_badges/measure?project=javiiariass_Calidad_PSM&metric=sqale_index)](https://sonarcloud.io/summary/new_code?id=javiiariass_Calidad_PSM)|[![Maintainability Rating](https://sonarcloud.io/api/project_badges/measure?project=javiiariass_Calidad_PSM&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=javiiariass_Calidad_PSM)|


[![Quality gate](https://sonarcloud.io/api/project_badges/quality_gate?project=javiiariass_Calidad_PSM)](https://sonarcloud.io/summary/new_code?id=javiiariass_Calidad_PSM)

</div>

# Calidad_PSM: Medición del Software con PSM y PSM-CID

Proyecto individual de la asignatura **Calidad, Medición y Estimación de Productos y Procesos Software (CMEPPS)**, Curso 2026/2027 (Grado en Ingeniería Informática, Universidad de Huelva).

Aplicación Java de consola del **juego del ahorcado**, desarrollada en dos incrementos (`v1.0` y `v1.1`) aplicando **PSM / ISO 15939**, **PSP0.1** (con *Process Dashboard*) y trazabilidad con **GitHub Issues, Projects y Releases**.

---

## Documentación y entregables

- **E1 (Plan de Medición PSM):** [docs/E1_Plan_de_Medicion_PSM.md](docs/E1_Plan_de_Medicion_PSM.md)
- **Incremento 1 (`v1.0`, modo individual contra el sistema):**
  - Requisitos: [docs/Requisitos_v1.0.md](docs/Requisitos_v1.0.md)
  - Diseño técnico: [docs/Diseno_v1.0.md](docs/Diseno_v1.0.md)
  - **E2 (Informe intermedio y Release `v1.0`):** [docs/E2_Informe_Intermedio.md](docs/E2_Informe_Intermedio.md) | [Release v1.0](https://github.com/javiiariass/Calidad_PSM/releases/tag/v1.0)
- **Incremento 2 (`v1.1`, modo 2 jugadores al mejor de 5 y control de letras repetidas):**
  - Requisitos: [docs/Requisitos_v1.1.md](docs/Requisitos_v1.1.md)
  - Diseño técnico: [docs/Diseno_v1.1.md](docs/Diseno_v1.1.md)
  - **E3 (Release `v1.1` y mediciones PSP0.1 de ambos incrementos):** respaldo en `resources/` | [Release v1.1](https://github.com/javiiariass/Calidad_PSM/releases/tag/v1.1)
- **E4 (Informe individual final de evaluación):** *(próximamente)*

---

## Estructura del proyecto

```text
Calidad_PSM/
├── .github/               # CI (tests, JaCoCo, SonarCloud), CD (release automática) y reglas de revisión
├── docs/                  # Documentación PSM, requisitos, diseño e informes
├── resources/             # Respaldo pdash*.zip de Process Dashboard adjunto a cada release
├── src/main/java/         # Código fuente Java (juego del ahorcado v1.0 y v1.1)
├── src/test/java/         # Pruebas unitarias y de regresión JUnit 5
└── pom.xml                # Configuración Maven (Java 21, JUnit 5, JaCoCo, SonarCloud)
```

## Compilación, ejecución y pruebas

Al iniciar la aplicación se muestra un menú para elegir entre **1 jugador** (contra el sistema, `v1.0`) o **2 jugadores** (competición al mejor de 5 partidas con alternancia de roles y control de letras repetidas, `v1.1`).

```bash
./mvnw compile
./mvnw exec:java
./mvnw verify
```

Para jugar en modo de dos jugadores con lectura oculta sin eco (`System.console().readPassword()`), compila el JAR y ejecútalo desde una terminal interactiva:

```bash
./mvnw package
java -cp target/Calidad_PSM-1.1.jar calidadsa.calidad_psm.Calidad_PSM
```
