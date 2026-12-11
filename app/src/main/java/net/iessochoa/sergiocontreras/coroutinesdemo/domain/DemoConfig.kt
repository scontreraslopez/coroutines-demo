package net.iessochoa.sergiocontreras.coroutinesdemo.domain

// ---------------------------------------------------------------------------
// Parámetros de la demo: súbelos para que el bloqueo sea más evidente.
// ---------------------------------------------------------------------------
object DemoConfig {
    const val START_NUMBER = 2
    const val END_NUMBER = 100
    const val WORK_DELAY_MS = 250L      // simula que cada paso "cuesta" trabajo

    // Cada llamada a roll() es una tirada nueva. Pasa una semilla (seed = 42) para repetir la demo igual.
    val PRODUCER_DELAY: DelayRoll = DelayRoll.Normal(mean = WORK_DELAY_MS, std = 80)
    val CONSUMER_DELAY: DelayRoll = DelayRoll.Uniform(mean = WORK_DELAY_MS, dev = 150)
    const val BACKOFF_INITIAL_MS = 50L
    const val BACKOFF_MAX_MS = 800L
}
