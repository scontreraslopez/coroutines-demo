package net.iessochoa.sergiocontreras.coroutinesdemo

import androidx.compose.runtime.mutableStateListOf
import kotlin.math.sqrt

// ---------------------------------------------------------------------------
// Parámetros de la demo: súbelos para que el bloqueo sea más evidente.
// ---------------------------------------------------------------------------
const val START_NUMBER = 2
const val END_NUMBER = 100
const val WORK_DELAY_MS = 150L      // simula que cada paso "cuesta" trabajo
const val BACKOFF_INITIAL_MS = 50L
const val BACKOFF_MAX_MS = 800L

/** Lo que viaja por la cola entre productor y consumidor. */
sealed interface Tile {
    data class Prime(val value: Int) : Tile
    data object End : Tile          // tile especial: "ya no hay más primos"
}

/** Tile ya procesada: la que aparece en la columna 2. */
data class SqrtResult(val prime: Int, val sqrt: Double) {
    val label get() = "sqrt($prime) = ${"%.2f".format(sqrt)}"
}

class PrimeDemoState {
    /** Columna 1: tiles apilándose según se encuentran primos. */
    val primeColumn = mutableStateListOf<Int>()

    /** Columna 2: tiles tras calcular la raíz. */
    val sqrtColumn = mutableStateListOf<SqrtResult>()

    /** Cola entre los dos procesos (en un mundo con hilos habría que sincronizarla). */
    private val queue = ArrayDeque<Tile>()

    fun reset() {
        primeColumn.clear()
        sqrtColumn.clear()
        queue.clear()
    }

    /** Ejecuta TODO secuencialmente: primero productor, luego consumidor. */
    fun runSequential() {
        reset()
        findPrimes()      // <- no devuelve el control hasta acabar
        computeSqrts()    // <- ni empieza hasta que lo anterior termina
    }

    // --- Proceso 1: buscar primos ------------------------------------------
    private fun findPrimes() {
        // starting buscar primo
        for (n in START_NUMBER..END_NUMBER) {
            if (isPrime(n)) {
                queue.addLast(Tile.Prime(n))
                primeColumn.add(n)            // "apila" la tile en la columna 1
                Thread.sleep(WORK_DELAY_MS)   // simula coste de cálculo
            }
        }
        // end buscar primo
        queue.addLast(Tile.End)
    }

    // --- Proceso 2: raíz cuadrada ------------------------------------------
    private fun computeSqrts() {
        var backoff = BACKOFF_INITIAL_MS
        while (true) {
            val tile = queue.removeFirstOrNull()
            if (tile == null) {
                // Cola vacía: esperar y reintentar con backoff exponencial.
                // En esta versión secuencial NUNCA se ejecuta (el productor ya acabó
                // y dejó la tile End), pero con hilos será imprescindible.
                Thread.sleep(backoff)
                backoff = (backoff * 2).coerceAtMost(BACKOFF_MAX_MS)
                continue
            }
            backoff = BACKOFF_INITIAL_MS
            when (tile) {
                Tile.End -> return                    // tile especial: terminar
                is Tile.Prime -> {
                    Thread.sleep(WORK_DELAY_MS)
                    val result = SqrtResult(tile.value, sqrt(tile.value.toDouble()))
                    primeColumn.remove(tile.value)    // la tile sale de la columna 1...
                    sqrtColumn.add(result)            // ...y aparece en la columna 2
                }
            }
        }
    }

    private fun isPrime(n: Int): Boolean {
        if (n < 2) return false
        var i = 2
        while (i * i <= n) {
            if (n % i == 0) return false
            i++
        }
        return true
    }
}
