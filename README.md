# Laboratorio - Listas Enlazadas (A3)

Actividad A3 del curso de Estructura de Datos, donde se implementan 4 escenarios distintos
usando listas enlazadas propias, sin utilizar el API de colecciones de Java.

## Integrantes

- Derek Rodriguez - 1125999432
- Sara Vergara - 1095550795
- Brahian Toro - 1000065604

Universidad del Quindio, Facultad de Ingenieria, Programa de Ingenieria de Sistemas y Computacion.
Estructura de Datos - 2026-1. Profesor: Robinson Arias Munoz.

## Escenarios implementados

| Escenario | Descripcion | Estructura utilizada |
|-----------|-------------|---------------------|
| 1 - Panaderia | Sistema de turnos tipo FIFO | Lista simplemente enlazada |
| 2 - Navegador | Historial de paginas con retroceder/avanzar | Lista doblemente enlazada |
| 3 - Musica | Playlist que repite en ciclo | Lista circular simplemente enlazada |
| 4 - Juego | Turnos rotativos bidireccionales | Lista circular doblemente enlazada |

## Como compilar y ejecutar

Cada escenario es independiente. Desde la raiz del proyecto:

### Escenario 1 - Panaderia
```bash
javac -encoding UTF-8 -d out src/scenario1_bakery/*.java
java -cp out scenario1_bakery.Main
```

### Escenario 2 - Navegador
```bash
javac -encoding UTF-8 -d out src/scenario2_browser/*.java
java -cp out scenario2_browser.Main
```

### Escenario 3 - Playlist
```bash
javac -encoding UTF-8 -d out src/scenario3_music/*.java
java -cp out scenario3_music.Main
```

### Escenario 4 - Juego por turnos
```bash
javac -encoding UTF-8 -d out src/scenario4_game/*.java
java -cp out scenario4_game.Main
```

## Restriccion

No se utiliza ninguna clase del API de colecciones de Java (ArrayList, LinkedList, Queue, etc.).
Todas las estructuras de datos estan implementadas desde cero con nodos y referencias.
