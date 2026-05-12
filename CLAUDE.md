# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Compilación y ejecución

No hay Maven ni Gradle. El proyecto usa `javac` y `java` directamente. El directorio de salida de clases es `out/`.

```bash
# Compilar todo el proyecto
find src -name "*.java" | xargs javac -d out

# Ejecutar la aplicación (tablero por defecto 40×60)
java -cp out com.conway.Main

# Ejecutar con tamaño personalizado (rows cols)
java -cp out com.conway.Main 50 80

# Ejecutar los tests manuales del motor
java -cp out com.conway.test.GameEngineTest
```

## Arquitectura MVC

El proyecto sigue el patrón MVC estricto. Los tres paquetes no se cruzan: la vista nunca importa el controlador y el modelo nunca importa la vista.

### Modelo (`com.conway.model`)
- **`Grid`** — estado del tablero: `boolean[][]` de tamaño fijo. Bordes finitos con células siempre muertas fuera de límites. Método `copy()` usado para preservar el estado inicial.
- **`GameEngine`** — aplica las reglas de Conway. `nextGeneration(Grid)` crea siempre una nueva `Grid` sin modificar la actual (inmutabilidad durante el cálculo).

### Vista (`com.conway.view`)
- **`MainWindow`** — `JFrame` con `BorderLayout`: `GridPanel` en CENTER, `ControlPanel` en SOUTH.
- **`GridPanel`** — `JPanel` con renderizado custom vía `paintComponent`. Tamaño de celda fijo en 15px. Soporta click y arrastre para pintar/borrar células; el primer estado del clic determina si el gesto dibuja (`drawAlive=true`) o borra.
- **`ControlPanel`** — botones Start/Pause, Step, Clear, Reset; slider de velocidad invertido (50–1000ms, valor bajo = más rápido); labels de generación y población.

### Controlador (`com.conway.controller`)
- **`GameController`** — orquesta todo. Tiene referencia a `initialGrid` (estado original para Reset) y `currentGrid` (estado en evolución). Gestiona `javax.swing.Timer` para la animación; el timer corre en el EDT, sin hilos adicionales.

### Flujo de datos
```
Usuario (clic/drag) → GridPanel.CellClickListener → GameController → Grid.setAlive()
Tick del Timer       → GameController.stepSimulation() → GameEngine.nextGeneration() → GridPanel.setGrid() + repaint()
Botones ControlPanel → GameController (start/pause/step/clear/reset)
```

## Tests

No hay JUnit. Los tests están en `GameEngineTest` como `main()` manual. Validan el blinker (oscilador periodo 2) y el bloque (still life). Salen con `System.exit(1)` si alguno falla.

Para añadir nuevos tests, añadir casos en `GameEngineTest.main()` siguiendo el mismo patrón.

## Decisiones de diseño relevantes

- `GameEngine.nextGeneration()` nunca muta el `Grid` de entrada; siempre devuelve uno nuevo.
- `GridPanel` recibe el nuevo `Grid` vía `setGrid()` en cada paso de simulación (el controller reemplaza la referencia, no reutiliza la instancia).
- `GameController` guarda `initialGrid` como copia inmutable del estado de partida; Reset restaura desde ahí, no limpia.
- El slider de velocidad está invertido: valor bajo en el slider = delay bajo = simulación más rápida.
- Toda actualización de UI desde el controlador usa `SwingUtilities.invokeLater()`.
