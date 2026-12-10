package net.iessochoa.sergiocontreras.coroutinesdemo.ui.screens

import net.iessochoa.sergiocontreras.coroutinesdemo.domain.DemoConfig
import net.iessochoa.sergiocontreras.coroutinesdemo.domain.model.SqrtResult

/** Todo lo que la pantalla necesita pintar. Inmutable: se sustituye entero con copy(). */
data class PrimeUiState(
    /** Números en los que se buscan primos. */
    val range: IntRange = DemoConfig.START_NUMBER..DemoConfig.END_NUMBER,
    /** Columna 1: tiles apilándose según se encuentran primos. */
    val primes: List<Int> = emptyList(),
    /** Columna 2: tiles tras calcular la raíz. */
    val sqrts: List<SqrtResult> = emptyList(),
    /** De momento nunca se llega a ver a true (el hilo principal está bloqueado). Con corrutinas, sí. */
    val isRunning: Boolean = false,
)
