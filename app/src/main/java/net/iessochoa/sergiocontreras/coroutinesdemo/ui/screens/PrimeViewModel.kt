package net.iessochoa.sergiocontreras.coroutinesdemo.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import net.iessochoa.sergiocontreras.coroutinesdemo.domain.DemoConfig
import net.iessochoa.sergiocontreras.coroutinesdemo.domain.PrimeMath
import net.iessochoa.sergiocontreras.coroutinesdemo.domain.model.Tile
import kotlin.time.Duration.Companion.milliseconds

class PrimeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(PrimeUiState())
    val uiState: StateFlow<PrimeUiState> = _uiState.asStateFlow()

    /** Cola entre los dos procesos (en un mundo con hilos habría que sincronizarla). */
    private val queue = ArrayDeque<Tile>()

    // --- Eventos de la UI ----------------------------------------------------

    fun onStartClick() {
        viewModelScope.launch {
            //runSequential()
            runConcurrent()
        }
    }

    // --- Orquestación ----------------------------------------------------------

    /**
     * Ejecuta TODO secuencialmente: primero productor, luego consumidor.
     * OJO: se llama desde el hilo principal y lo bloquea hasta terminar.
     * Aquí es donde entrarán viewModelScope.launch, Dispatchers, Channel...
     */
    private suspend fun runSequential() {
        reset()
        _uiState.update { it.copy(isRunning = true) }
        findPrimes()      // <- no devuelve el control hasta acabar
        computeSqrts()    // <- ni empieza hasta que lo anterior termina
        _uiState.update { it.copy(isRunning = false) }
    }

    private suspend fun runConcurrent() {
        reset()
        _uiState.update { it.copy(isRunning = true) }
        coroutineScope {                  // no termina hasta que acaban sus dos hijas
            launch { findPrimes() }
            launch { computeSqrts() }
        }
        _uiState.update { it.copy(isRunning = false) }     // aquí ya han acabado las dos

    }

    private fun reset() {
        queue.clear()
        _uiState.update { PrimeUiState(range = it.range) }   // limpia las columnas, conserva el rango
    }

    // --- Proceso 1: buscar primos (productor) --------------------------------
    private suspend fun findPrimes() {
        for (n in _uiState.value.range) {
            if (PrimeMath.isPrime(n)) {
                queue.addLast(Tile.Prime(n))
                _uiState.update { it.copy(primes = it.primes + n) }   // "apila" la tile en la columna 1
                delay(DemoConfig.PRODUCER_DELAY.roll().milliseconds)        // simula coste de cálculo (una tirada nueva cada vez)
            }
        }
        queue.addLast(Tile.End)
    }

    // --- Proceso 2: raíz cuadrada (consumidor) -------------------------------
    private suspend fun computeSqrts() {
        var backoff = DemoConfig.BACKOFF_INITIAL_MS
        while (true) {
            val tile = queue.removeFirstOrNull()
            if (tile == null) {
                // Cola vacía: esperar y reintentar con backoff exponencial.
                // En esta versión secuencial NUNCA se ejecuta (el productor ya acabó
                // y dejó la tile End), pero con hilos será imprescindible.
                delay(backoff.milliseconds)
                backoff = (backoff * 2).coerceAtMost(DemoConfig.BACKOFF_MAX_MS)
                continue
            }
            backoff = DemoConfig.BACKOFF_INITIAL_MS
            when (tile) {
                Tile.End -> return                    // tile especial: terminar
                is Tile.Prime -> {
                    delay(DemoConfig.CONSUMER_DELAY.roll().milliseconds)    // una tirada nueva por tile
                    val result = PrimeMath.sqrtOf(tile.value)
                    _uiState.update {
                        it.copy(
                            primes = it.primes - tile.value,   // la tile sale de la columna 1...
                            sqrts = it.sqrts + result,         // ...y aparece en la columna 2
                        )
                    }
                }
            }
        }
    }
}
