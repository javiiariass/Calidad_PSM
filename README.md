# Calidad_PSM: Medición del Software con PSM y PSM-CID

Proyecto individual de la asignatura **Calidad, Medición y Estimación de Productos y Procesos Software (CMEPPS)**, Curso 2026/2027 (Grado en Ingeniería Informática, Universidad de Huelva).

Aplicación Java de consola del **juego del ahorcado**, desarrollada en dos incrementos (`v1.0` y `v1.1`) aplicando **PSM / ISO 15939**, **PSP0.1** (con *Process Dashboard*) y trazabilidad con **GitHub Issues, Projects y Releases**.

---

## Documentación y entregables

- **E1 (Plan de Medición PSM):** [docs/E1_Plan_de_Medicion_PSM.md](docs/E1_Plan_de_Medicion_PSM.md)
- **Requisitos v1.0:** [docs/Requisitos_v1.0.md](docs/Requisitos_v1.0.md)
- **Diseño técnico v1.0:** [docs/Diseno_v1.0.md](docs/Diseno_v1.0.md)
- **E2 (Incremento 1 `v1.0` e informe intermedio):** *(próximamente: enlace a documentación y Release `v1.0`)*
- **E3 (Incremento 2 `v1.1` y datos estructurados):** *(próximamente: enlace a documentación y Release `v1.1`)*
- **E4 (Informe individual final de evaluación):** *(próximamente)*

---

## Estructura del proyecto

```text
Calidad_PSM/
├── docs/                  # Documentación PSM, planes e informes (Markdown / PDF)
├── src/main/java/         # Código fuente Java (juego del ahorcado)
└── pom.xml                # Configuración Maven
```

## Compilación y ejecución

```bash
mvn compile
mvn exec:java
```
