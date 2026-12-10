# Coroutines Demo

Proyecto **didáctico** para aprender y explicar las *coroutines* de Kotlin con una app Android (Jetpack Compose) muy sencilla.

## ¿Qué hace la app?

Dos procesos colaboran a través de una cola:

1. **Productor**: recorre un rango de números (por defecto `2..100`) y va encontrando los **primos**. Cada primo aparece como una tile en la columna *"Primos encontrados"*.
2. **Consumidor**: toma los primos de la cola, calcula su **raíz cuadrada** y mueve la tile a la columna *"Raíces calculadas"*.

Cada paso "cuesta" un tiempo simulado (`WORK_DELAY_MS`), así se aprecia a simple vista qué está pasando en cada momento.

El punto de partida es una versión **secuencial y bloqueante** (primero todo el productor, luego todo el consumidor, y con el hilo principal congelado). A partir de ahí se va transformando, paso a paso, en una versión concurrente con coroutines.

## Ramas

| Rama | Para qué sirve |
|------|----------------|
| `main` | **Punto de comienzo** de lo que se explica. Es el código sobre el que se trabaja en clase. |
| `solution` | La **solución** ya hecha, por si hay alguna duda. Cada paso es un commit (`Paso 1`, `Paso 2`...), así que se puede ver la evolución con `git log`. |

Para ver la solución:

```bash
git checkout solution
git log --oneline
```

## Estructura del código

```
app/src/main/java/.../coroutinesdemo/
├── domain/
│   ├── DemoConfig.kt      # Parámetros de la demo (rango, retardos...)
│   ├── PrimeMath.kt       # Lógica pura: ¿es primo? y raíz cuadrada
│   └── model/Tile.kt      # Elementos que viajan por la cola
└── ui/
    ├── components/        # Composables de las tiles y las columnas
    └── screens/
        ├── PrimeScreen.kt     # Pantalla (PrimeRoute con estado + PrimeScreen sin estado)
        ├── PrimeUiState.kt    # Estado inmutable que pinta la pantalla
        └── PrimeViewModel.kt  # Aquí está la orquestación: el archivo que se va modificando
```

Casi todo el trabajo de la clase ocurre en `PrimeViewModel.kt`.

## Qué se practica

- Por qué bloquear el hilo principal es un problema (`Thread.sleep`).
- Funciones `suspend` y `delay` frente a `Thread.sleep`.
- `viewModelScope.launch` para lanzar trabajo desde el ViewModel.
- Dos coroutines que se turnan y colaboran (`coroutineScope` + `launch`).
- Estado de UI con `StateFlow` y `collectAsStateWithLifecycle`.

## Cómo ejecutarlo

1. Abre el proyecto en **Android Studio**.
2. Elige la rama (`main` o `solution`).
3. Ejecuta la app en un emulador o dispositivo (minSdk 26).
4. Pulsa el botón **"Buscar primos"** y observa las dos columnas.
