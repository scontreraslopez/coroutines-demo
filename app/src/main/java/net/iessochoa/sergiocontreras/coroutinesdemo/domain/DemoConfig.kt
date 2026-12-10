package net.iessochoa.sergiocontreras.coroutinesdemo.domain

// ---------------------------------------------------------------------------
// Parámetros de la demo: súbelos para que el bloqueo sea más evidente.
// ---------------------------------------------------------------------------
object DemoConfig {
    const val START_NUMBER = 2
    const val END_NUMBER = 100
    const val WORK_DELAY_MS = 150L      // simula que cada paso "cuesta" trabajo
    const val BACKOFF_INITIAL_MS = 50L
    const val BACKOFF_MAX_MS = 800L
}
