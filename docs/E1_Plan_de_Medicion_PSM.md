# Plan de Medición PSM (Entrega E1)

**Asignatura:** Calidad, Medición y Estimación de Productos y Procesos Software (CMEPPS)
**Curso:** 2026/2027 (Grado en Ingeniería Informática, Universidad de Huelva)  
**Alumno:** Javier Arias Fuentes  
**Repositorio:** [https://github.com/javiiariass/Calidad_PSM](https://github.com/javiiariass/Calidad_PSM)  
**Fecha:** 6 de diciembre de 2026  

---

## 1. Introducción y alcance

Este documento recoge el plan de medición basado en **PSM** e **ISO/IEC 15939** para el desarrollo individual del juego del ahorcado en Java por consola. El proyecto se desarrolla en dos incrementos:

- **Incremento 1 (`v1.0`):** partida contra el sistema con una palabra predefinida, guiones, letras acertadas, dibujo del ahorcado hasta 6 fallos y resultado final.
- **Incremento 2 (`v1.1`):** ampliación sobre `v1.0` con modo para dos jugadores al mejor de 5 partidas, control de letras repetidas sin restar intento y comprobación de regresión sobre `v1.0`, aplicando una mejora sacada de los datos del primer incremento.

Para medir el proceso se combinarán **Process Dashboard** (con plantilla `PSP0.1`) y **GitHub** (Issues, Project, ramas, Pull Requests y Releases).

---

## 2. Necesidades de información

Siguiendo el estándar ISO/IEC 15939 y el apartado 4.1 del enunciado, se definen cuatro necesidades de información. En cada una se pasa de los atributos observables a medidas base, medidas derivadas e indicadores que sirvan para interpretar resultados y tomar decisiones.

Para las comparaciones con el grupo en el informe final (`E4`), cuando se utilice la razón respecto al valor medio o mediano del grupo (`Valor propio / Valor medio del grupo`), se usará una clasificación en 5 rangos (como en los ejemplos de clase): `< 0,70` muy bajo, `0,70 a 0,90` bajo, `0,90 a 1,10` normal, `1,10 a 1,30` alto y `>= 1,30` muy alto.

### 2.1. Esfuerzo y precisión de estimación

**Categoría PSM:** Planificación y progreso / Recursos y costes / Desempeño del proceso.  
**Preguntas:**
- ¿Cuánto esfuerzo real he dedicado a cada incremento frente a lo que estimé al principio?
- ¿Cómo se reparte mi tiempo entre las fases de PSP y qué diferencia hay respecto al grupo?
- ¿Estimo mejor en `v1.1` que en `v1.0`?

**Atributos:** tiempo estimado y tiempo real de trabajo por incremento y por fase.  
**Medidas base:**
- Esfuerzo estimado del incremento (`min`).
- Esfuerzo real por fase PSP (`Planning`, `Design`, `Code`, `Compile`, `Test`, `Postmortem`) y esfuerzo real total (`min`).

**Medidas derivadas:**
- Error porcentual firmado de estimación:
  $$\text{Error (\%)} = \frac{\text{Esfuerzo real} - \text{Esfuerzo estimado}}{\text{Esfuerzo estimado}} \times 100$$
- Error porcentual absoluto: $|\text{Error (\%)}|$.
- Porcentaje de esfuerzo por fase sobre el total del incremento.
- Productividad física: $\text{LOC} / \text{horas de esfuerzo}$ (solo como referencia, nunca como medida única de productividad).

**Indicadores y criterios de interpretación:**
- Evolución de la desviación de estimación entre `v1.0` y `v1.1`: un valor positivo indica subestimación y uno negativo sobreestimación; el objetivo es acercar el error absoluto a `0%` en `v1.1`.
- Perfil porcentual por fases comparado entre `v1.0`, `v1.1` y las estadísticas del grupo (usando los 5 rangos anteriores).

**Fuente y periodicidad:** Process Dashboard (`PSP0.1`). Estimación al iniciar `Planning`, tiempos en vivo durante el desarrollo y cierre en `Postmortem` de cada incremento.  
**Decisiones:** ajustar la estimación de `v1.1` apoyándome en el esfuerzo real de `v1.0` y corregir desequilibrios entre fases si alguna consume demasiado tiempo sin aportar calidad.

---

### 2.2. Defectos y calidad

**Categoría PSM:** Calidad del producto / Recursos y costes.  
**Preguntas:**
- ¿Cuántos defectos cometo y en qué fases los introduzco y los elimino?
- ¿Qué parte de mi tiempo se va en encontrar y corregir fallos?
- ¿Aparecen fallos de regresión en las funciones de `v1.0` al implementar `v1.1`?
- ¿Hay relación entre el tiempo que dedico a planificar/diseñar y los defectos que aparecen después?

**Atributos:** defectos inyectados, defectos eliminados, tiempo de corrección y fallos de regresión.  
**Medidas base:**
- Número de defectos por fase de inyección y por fase de eliminación.
- Minutos dedicados a corregir defectos (*Defect Log*).
- Número de fallos de regresión en `v1.1` sobre requisitos de `v1.0`.
- Casos de prueba ejecutados y superados por versión.

**Medidas derivadas:**
- Densidad de defectos: $\text{Defectos totales} / (\text{LOC} / 100)$ (defectos por cada 100 LOC).
- *Failure COQ (%)*: porcentaje del tiempo total dedicado a detectar y corregir fallos.
- Distribución porcentual de defectos por fase de introducción y eliminación.

**Indicadores y criterios de interpretación:**
- Comparación de densidad de defectos y *Failure COQ* entre `v1.0` y `v1.1`, y posición respecto al grupo mediante los 5 rangos sobre la media/mediana grupal.
- Contraste de defectos de regresión en `v1.1` (`0` esperado al cerrar la Issue de regresión).
- Cruce cualitativo entre el tiempo dedicado a `Planning`/`Design` y la cantidad de defectos que llegan hasta `Test`.

**Fuente y periodicidad:** *Defect Log* de Process Dashboard (registrando cada fallo en cuanto ocurre), Issue de regresión (`Bug`) en GitHub y comprobación de pruebas al cierre de cada incremento.  
**Decisiones:** formular la hipótesis de mejora tras `v1.0` (por ejemplo, reforzar el diseño o la revisión antes de compilar/probar) y validar si una versión cumple los requisitos antes de publicar la *release*.

---

### 2.3. Tamaño y complejidad estructural

**Categoría PSM:** Tamaño y estabilidad.  
**Preguntas:**
- ¿Qué tamaño físico tiene el código en `v1.0` y cuánto cambia en `v1.1`?
- ¿Cómo se reparte el código en clases y métodos entre ambas versiones?

**Atributos:** tamaño físico del código fuente y estructura en clases y métodos.  
**Medidas base:**
- `LOC` totales de `v1.0` y `v1.1`, y `LOC` añadidas o modificadas en `v1.1`.
- Número de clases y número de métodos en `src/main/java`.
- Opcionalmente, complejidad ciclomática por método para calcular `WMC` si se aplica la misma herramienta estática en ambas versiones.

**Medidas derivadas:**
- Diferencia de tamaño entre incrementos (`LOC v1.1 - LOC v1.0`).
- Media de `LOC` por clase y por método.
- `WMC` por clase (suma de la complejidad ciclomática de sus métodos, solo si se utiliza).

**Indicadores y criterios de interpretación:**
- Evolución del tamaño y del número de clases/métodos entre `v1.0` y `v1.1`, y comparación con el grupo teniendo en cuenta diferencias de diseño y estilo de programación.
- Si se calcula `WMC`, revisar si alguna clase concentra una complejidad muy superior al resto.

**Fuente y periodicidad:** código fuente en `src/main/java` en los *commits* etiquetados como `v1.0` y `v1.1`, medido con el contador de LOC integrado en Process Dashboard en la fase `Postmortem`.  
**Decisiones:** valorar si conviene dividir alguna clase o método antes de ampliar el código en `v1.1` para facilitar el mantenimiento y evitar regresiones.

---

### 2.4. Progreso y entrega

**Categoría PSM:** Planificación y progreso / Efectividad tecnológica.  
**Preguntas:**
- ¿Se completan todas las Issues planificadas en cada iteración?
- ¿Cuánto tiempo de calendario tarda cada Issue desde que se empieza hasta que se cierra?
- ¿Cómo evoluciona la publicación de *releases* y en qué se diferencia de las métricas DORA?

**Atributos:** unidades de trabajo comprometidas y completadas, fechas de inicio/cierre y publicaciones en GitHub.  
**Medidas base:**
- Número de Issues comprometidas y completadas por iteración.
- Fechas reales de inicio (`In progress` / rama creada) y cierre (*merge* del Pull Request) de cada Issue.
- Etiqueta (`v1.0`, `v1.1`), fecha y *commit* de cada *GitHub Release*, junto con las fechas de los *commits* relevantes.

**Medidas derivadas:**
- Cumplimiento del compromiso:
  $$\text{Cumplimiento (\%)} = \frac{\text{Unidades completadas}}{\text{Unidades comprometidas}} \times 100$$
- *Cycle time* de cada Issue: diferencia entre fecha de cierre y fecha de inicio (en tiempo de calendario, solo cuando existan ambas marcas reales).

**Indicadores y criterios de interpretación:**
- Grado de cumplimiento del plan en cada Milestone (`100%` requerido antes de publicar cada *release*).
- Comparación entre *cycle time* (duración de calendario en GitHub) y esfuerzo efectivo (minutos en Process Dashboard).
- Análisis de la entrega de `v1.0` y `v1.1` dejando claro que una *GitHub Release* académica **no es un despliegue en producción**, por lo que no equivale a las métricas oficiales de DORA.

**Fuente y periodicidad:** GitHub (Milestones, Issues, Project, Pull Requests y Releases), actualizado durante el trabajo y consolidado al cerrar `E2` y `E3`.  
**Decisiones:** comprobar si alguna tarea se atasca durante varios días, revisar el alcance del sprint y verificar que todas las tareas están cerradas antes de etiquetar la versión.

---

## 3. Catálogo de medidas seleccionadas (Anexo I)

De la tabla del Anexo I se recogen todas las medidas mínimas (`M`), la condicionada (`C`) y las ampliaciones (`A`) directamente obtenibles de Process Dashboard y GitHub:

| Categoría PSM | Concepto | Medida | Fuente | Nivel |
| :--- | :--- | :--- | :--- | :---: |
| Planificación y progreso | Esfuerzo previsto y real | Estimación, esfuerzo real y desviación (%) | Process Dashboard | M |
| Planificación y progreso | Cumplimiento del plan | Issues comprometidas y completadas (%) | GitHub Issues | M |
| Planificación y progreso | Duración del trabajo | Fechas inicio/cierre y *cycle time* | GitHub Issues / PRs | C |
| Recursos y costes | Esfuerzo por actividad | Minutos y % por fase PSP | Process Dashboard | M |
| Recursos y costes | Esfuerzo de corrección | Minutos eliminando defectos (*Failure COQ*) | Process Dashboard | A |
| Tamaño y estabilidad | Tamaño físico | `LOC` por versión y añadidas/modificadas | Contador LOC de PD | M |
| Tamaño y estabilidad | Tamaño estructural | Número de clases y métodos (y `WMC` opcional) | Código Java | A |
| Calidad del producto | Inyección de defectos | Defectos por fase de introducción | Process Dashboard | M |
| Calidad del producto | Eliminación de defectos | Defectos por fase de detección/eliminación | Process Dashboard | M |
| Calidad del producto | Regresión | Fallos en funciones de `v1.0` durante `v1.1` | Defect Log / GitHub | A |
| Desempeño del proceso | Precisión y evolución | Error firmado/absoluto y evolución `v1.0` vs. `v1.1` | Ambas fuentes | M / A |
| Efectividad tecnológica | Publicación y entrega | Releases `v1.0`/`v1.1` (etiqueta, fecha, commit) | GitHub Releases | A |

---

## 4. Uso de Process Dashboard y GitHub

### 4.1. Registro en Process Dashboard (`PSP0.1`)

En Process Dashboard se ha creado el proyecto `Calidad_PSM` y dentro de él una plantilla **`PSP0.1`** para `Incremento 1 (v1.0)` (y se creará otra `PSP0.1` para `Incremento 2 (v1.1)`), registrando sus seis fases: `Planning`, `Design`, `Code`, `Compile`, `Test` y `Postmortem`.

Dos decisiones propias sobre cómo se registra la fase de `Planning` en este proyecto:

1. **Configuración inicial dentro de `Planning` en `v1.0`:** La creación y configuración del proyecto en GitHub (Milestones, Project, iteraciones e Issues), la puesta a punto de Process Dashboard y la elaboración de este plan forman parte de `Planning` del Incremento 1, por lo que esta fase tendrá una duración mayor en `v1.0` que en `v1.1`.
2. **Más peso a la planificación en un entorno asistido por IA:** Dado que hoy en día la inteligencia artificial forma parte habitual del desarrollo de software, he decidido dedicar más tiempo a la fase de planificación (decidir qué guardarraíles aplicar a la IA y qué métodos de revisión y pruebas seguir) en lugar de centrar el grueso del tiempo en picar código a mano, acercando el proceso a un entorno laboral actual. En `v1.0`, Process Dashboard reparte el tiempo estimado de forma automática con porcentajes por defecto al no tener histórico previo; al cerrar `v1.0`, la herramienta actualizará los porcentajes con mis datos reales para `v1.1`.

### 4.2. Guardarraíles para la IA y revisión de código

Para trabajar con asistencia de IA manteniendo el control técnico sobre el código que entra en `main`, se establecen los siguientes guardarraíles y mecanismos de revisión:

- **Protección de la rama `main`:** bloqueada frente a cambios directos; toda integración exige un Pull Request revisado y aprobado manualmente por mí.
- **Análisis y revisión automática en PRs:** integración de **SonarCloud** (análisis estático de calidad y complejidad) y **CodeRabbit** (revisión automática del *diff*) en cada Pull Request.
- **CI/CD con tests y cobertura mínima:** flujo automatizado que exige pasar los tests de Maven y alcanzar un mínimo de cobertura antes de permitir el *merge*.
- **Trazabilidad de defectos:** cualquier fallo detectado en la revisión manual, en SonarCloud/CodeRabbit o en los tests de Maven se registra en el *Defect Log* de Process Dashboard.

### 4.3. Organización y trazabilidad en GitHub

En el repositorio `javiiariass/Calidad_PSM` se mantiene el trabajo trazado de principio a fin:

- **4 Milestones:** `E1 Entrega de plan de medición` (6 dic.), `E2 Entrega versión 1.0` (15 dic.), `E3 Entrega V1.1 y mediciones` (20/21 dic.) y `E4 Entrega informe individual` (11 ene.).
- **GitHub Project (`Iterative development`):** con 2 iteraciones (`Iteration 1` del 7 al 15 dic. e `Iteration 2` del 16 al 20 dic.) y las 11 Issues etiquetadas como `Feature`, `Task` o `Bug`.
- **Flujo por Issue:** al empezar una tarea se pasa a `In progress`, se crea una rama vinculada a la Issue, se hacen *commits* descriptivos y al terminar se abre un Pull Request a `main` con `Closes #<id>` para cerrarla y pasarla a `Done`.
- **Releases:** al completar cada Milestone se publicará la *release* correspondiente (`v1.0` en E2 y `v1.1` en E3) con notas de versión, instrucciones de ejecución y respaldos PSP, sin reescribir el historial ni las etiquetas después de entregar.

---

## 5. Control y verificación de las mediciones

- **Conteo de tamaño:** las `LOC` (`v1.0` y `v1.1`, incluidas añadidas y modificadas) se miden siempre con el **contador de LOC integrado en Process Dashboard** sobre `src/main/java`. Clases y métodos se cuentan sobre esos mismos archivos en cada *release*.
- **Tiempos y defectos:** el cronómetro solo corre en trabajo efectivo (las pausas se detienen o se anotan como interrupción) y los defectos se registran en el *Defect Log* en cuanto aparecen.
- **Datos no disponibles:** si falta una marca temporal o no se aplica una medida opcional, se indica según la plantilla oficial de `E3` y nunca se sustituye por `0`.
- **Comprobación previa a `E2` y `E3`:** antes de publicar cada *release* y exportar `pdash*.zip`, se verifica que las Issues del Milestone están cerradas y que las fechas de GitHub cuadran con el *Time Log*.
