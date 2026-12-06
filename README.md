# Simulador de algoritmos de planificación de disco

Proyecto de Sistemas Operativos desarrollado en Java (NetBeans). Simula la
planificación del cabezal de un disco usando estructuras de datos propias
(colas, pilas y listas), sin las colecciones de `java.util`.

## Algoritmos implementados

| Algoritmo | Estructura principal |
|---|---|
| FCFS | `ColaCircular` |
| SSTF | `ListaDoble` |
| SCAN | `ListaDoble` ordenada |
| C-SCAN | `ListaDobleCircular` |
| LOOK | `ListaDoble` ordenada |
| C-LOOK | `ListaDobleCircular` |
| SCAN de N pasos | `ColaCircular` + `ListaDoble` |
| F-SCAN | `MultiColaCircular` (2 colas) |
| LIFO | `Pila` |
| Prioridad | `MultiColaCircular` |
| RSS (aleatorio) | `ListaDoble` |

## Estructura del proyecto

```
src/
├── algoritmos/          Un archivo por algoritmo
├── estructuras/         ColaCircular, Pila, ListaDoble, ListaDobleCircular, ...
├── soporte/             Recorrido (medidas de rendimiento) y Entrada (teclado)
└── algoritmosdedisco/   Programa principal
```

## Medidas de rendimiento

Para cada algoritmo se calcula:

- **Costo:** número de pistas que recorre el cabezal.
- **Longitud media de búsqueda:** costo / número de peticiones.
- **Tiempo total de búsqueda:** costo × tiempo entre pistas.
- **Desviación estándar** de las distancias entre movimientos consecutivos.

En C-SCAN y C-LOOK el salto de retorno del cabezal cuenta como movimiento
(se puede cambiar con la constante `CONTAR_SALTO` en `soporte/Recorrido.java`).

## Cómo ejecutarlo

1. Abrir la carpeta del proyecto con NetBeans (*File > Open Project*).
2. Para probar un algoritmo, ejecutar su clase (clic derecho > *Run File*),
   por ejemplo `algoritmos/SCAN.java`. Cada uno tiene su propio `main` y
   pide por teclado los datos del disco y las peticiones.

## Autor

Nombre del estudiante — Sistemas Operativos
