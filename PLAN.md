# Plan de Desarrollo: Juego de la Vida (Conway's Game of Life)

## 1. Resumen del Proyecto

Implementar una versión visual e interactiva del **Juego de la Vida** del matemático británico **John Horton Conway** utilizando **Java** y la librería gráfica **Swing**.

El Juego de la Vida es un autómata celular de cero jugadores. Consiste en una malla (retícula) de células cuadradas, cada una con dos estados posibles: **viva** o **muerta**. La evolución del sistema se determina exclusivamente por un estado inicial y un conjunto de reglas sencillas aplicadas de forma simultánea en cada generación.

### Reglas del Juego
1. **Nace**: Una célula muerta con exactamente **3 vecinos vivos** pasa a estar viva en la siguiente generación.
2. **Sobrevive**: Una célula viva con **2 o 3 vecinos vivos** permanece viva.
3. **Muere por sobrepoblación**: Una célula viva con **más de 3 vecinos** muere.
4. **Muere por aislamiento**: Una célula viva con **menos de 2 vecinos** (0 o 1) muere.

*(Vecinos = 8 celdas adyacentes, incluyendo diagonales).*

---

## 2. Objetivos

- Crear una aplicación de escritorio funcional y visualmente clara.
- Permitir al usuario configurar el estado inicial del tablero de forma interactiva.
- Visualizar la evolución de las generaciones en tiempo real.
- Proporcionar controles básicos: iniciar, pausar, reiniciar, limpiar, ajustar velocidad.
- (Opcional) Incluir patrones predefinidos clásicos (planeador, blinker, etc.).

---

## 3. Arquitectura Propuesta: MVC

Se utilizará el patrón **Modelo-Vista-Controlador (MVC)** para mantener la lógica de negocio desacoplada de la interfaz gráfica.

```
┌─────────────────────────────────────────────┐
│                    VISTA                      │
│   (JFrame, JPanel, JButtons, Swing Timer)   │
│         Renderizado del tablero               │
└──────────────┬──────────────────────────────┘
               │ Eventos de usuario / Actualizaciones UI
               ▼
┌─────────────────────────────────────────────┐
│                 CONTROLADOR                 │
│   (Gestiona la interacción, orquesta el     │
│    ciclo de vida: play, pause, step)        │
└──────────────┬──────────────────────────────┘
               │ Consultas / Comandos
               ▼
┌─────────────────────────────────────────────┐
│                    MODELO                     │
│   (Lógica del autómata: matriz de células,  │
│    cálculo de vecinos, aplicación de reglas) │
└─────────────────────────────────────────────┘
```

---

## 4. Estructura del Proyecto

```
game-of-life/
├── src/
│   └── com/
│       └── conway/
│           ├── Main.java                 # Punto de entrada
│           ├── model/
│           │   ├── Grid.java             # Representación del tablero (matriz de booleanos/enteros)
│           │   └── GameEngine.java         # Aplicación de reglas y evolución de generaciones
│           ├── view/
│           │   ├── MainWindow.java       # JFrame principal
│           │   ├── GridPanel.java        # JPanel personalizado para dibujar la cuadrícula
│           │   └── ControlPanel.java       # Panel con botones y sliders (play, pause, clear, velocidad)
│           └── controller/
│               └── GameController.java   # Enlace entre la vista y el modelo, manejo de eventos
├── PLAN.md
└── README.md
```

---

## 5. Componentes Detallados

### 5.1 Modelo

- **`Grid`**:
  - Atributos: `rows`, `cols`, matriz bidimensional de estados (ej. `boolean[][]` o `int[][]`).
  - Métodos: `toggleCell(int x, int y)`, `clear()`, `getCellState(int x, int y)`, `setCellState(...)`.
  - Consideración de bordes: se implementará un **tablero finito con bordes muertos** (células fuera de los límites se consideran siempre muertas) para simplificar la primera versión.

- **`GameEngine`**:
  - Método principal: `nextGeneration(Grid current) -> Grid next`.
  - Lógica interna:
    1. Iterar por cada célula de la matriz actual.
    2. Contar vecinos vivos respetando los límites del tablero.
    3. Aplicar las 4 reglas de Conway.
    4. Generar y devolver una nueva matriz con el estado siguiente (evita modificar la matriz actual durante el cálculo).

### 5.2 Vista (Swing)

- **`MainWindow`**:
  - Extiende `JFrame`.
  - Layout: `BorderLayout`.
  - Integra `GridPanel` en el centro y `ControlPanel` en la parte inferior (o superior).

- **`GridPanel`**:
  - Extiende `JPanel`.
  - Sobrescribe `paintComponent(Graphics g)`.
  - Dibuja líneas de cuadrícula y rellena con color las células vivas.
  - Escucha `MouseListener` para permitir al usuario "pintar" células vivas con clic o arrastre.
  - Parámetros configurables: tamaño de celda en píxeles, colores.

- **`ControlPanel`**:
  - Extiende `JPanel`.
  - Componentes:
    - `JButton btnStart` / `btnPause`
    - `JButton btnStep` (avanzar una generación manualmente)
    - `JButton btnClear` (limpiar tablero)
    - `JSlider sldSpeed` (controlar el intervalo del timer, ej. entre 50ms y 1000ms)
    - `JLabel lblGeneration` (contador de generaciones)

### 5.3 Controlador

- **`GameController`**:
  - Referencias a `GameEngine`, `Grid` (estado actual) y a los componentes de la vista.
  - Gestiona un `javax.swing.Timer` para la evolución automática.
  - Acciones principales:
    - `startSimulation()`: inicia el `Timer`.
    - `pauseSimulation()`: detiene el `Timer`.
    - `stepSimulation()`: avanza una generación y solicita repintado.
    - `resetSimulation()`: limpia el grid y reinicia contadores.
    - `onCellClicked(int x, int y)`: alterna el estado de una célula solo si la simulación está pausada (o permitir edición en caliente según decisión de diseño).

---

## 6. Fases de Desarrollo

### Fase 1: Modelo y Lógica Core
- [ ] Crear clase `Grid` con matriz de estados y métodos básicos.
- [ ] Implementar `GameEngine` con el algoritmo de conteo de vecinos y transición de estados.
- [ ] Escribir pruebas unitarias simples (JUnit) para validar reglas en patrones conocidos (blinker, block).

### Fase 2: Interfaz Gráfica Básica
- [ ] Crear `MainWindow` y `GridPanel`.
- [ ] Dibujar la cuadrícula y células vivas/muertas.
- [ ] Implementar interacción con ratón para activar/desactivar células.

### Fase 3: Control y Animación
- [ ] Crear `ControlPanel` con botones y slider.
- [ ] Implementar `GameController`.
- [ ] Integrar `javax.swing.Timer` para bucle de animación.
- [ ] Conectar eventos de la vista al controlador.

### Fase 4: Pulido y Funcionalidades Adicionales
- [ ] Mostrar contador de generaciones y población.
- [ ] Ajustar colores y estilos visuales.
- [ ] (Opcional) Cargar patrones predefinidos desde archivo o menú.
- [ ] (Opcional) Permitir cambiar el tamaño del tablero.
- [ ] (Opcional) Implementar zoom o desplazamiento (scroll) si el tablero es grande.

### Fase 5: Documentación y Entrega
- [ ] Redactar `README.md` con instrucciones de compilación y ejecución.
- [ ] Revisión de código y limpieza.

---

## 7. Detalles Técnicos

- **Lenguaje**: Java 17+ (o la versión disponible en el entorno).
- **Librería gráfica**: Swing (incluida en JDK).
- **Build**: Se puede compilar y ejecutar directamente con `javac` y `java`, o gestionar con Maven/Gradle si se añaden dependencias (JUnit).
- **Timer**: `javax.swing.Timer` es la elección adecuada porque ejecuta su `ActionListener` en el **Event Dispatch Thread (EDT)** de Swing, evitando problemas de concurrencia en la UI.
- **Renderizado**: Dibujo customizado en `JPanel` mediante `Graphics` o `Graphics2D` (anti-aliasing opcional).

---

## 8. Consideraciones de Diseño

- **Inmutabilidad temporal**: Al calcular la siguiente generación, se debe crear una nueva matriz basada en la anterior. No modificar la matriz actual mientras se itera, para mantener la simultaneidad de las actualizaciones.
- **Performance**: Para tableros moderados (ej. 100x100), el cálculo es trivial. Si se escala a tableros muy grandes (1000x1000+), considerar optimizaciones como HashSet de solo células vivas (sparse array) o paralelización.
- **Experiencia de usuario**:
  - Permitir editar el tablero mientras está pausado.
  - Feedback visual inmediato al hacer clic.
  - Velocidad de simulación ajustable en tiempo real.

---

## 9. Mejoras Futuras (Backlog)

- Soporte para **tablero infinito** (conceptualmente) mediante desplazamiento de coordenadas.
- **Librería de patrones**: menú desplegable para insertar estructuras clásicas (Glider, Gosper Glider Gun, etc.).
- **Exportar/Importar** configuraciones de tablero (formato RLE u otro estándar del Juego de la Vida).
- **Cambio de reglas**: permitir al usuario experimentar con reglas alternativas (variantes del autómata celular).
- Implementar la lógica de cálculo en un **hilo separado** (`SwingWorker`) si la complejidad crece, para no bloquear el EDT, aunque para el alcance inicial no es necesario.

---

## 10. Referencias

- [Juego de la vida - Wikipedia](https://es.wikipedia.org/wiki/Juego_de_la_vida)
- Conway, J. H. (1970). "The Game of Life". *Scientific American*.
