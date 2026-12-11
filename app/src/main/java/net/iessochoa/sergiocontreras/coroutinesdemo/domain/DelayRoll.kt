package net.iessochoa.sergiocontreras.coroutinesdemo.domain

import java.util.Random

/**
 * Una "tirada" de retardo: cada llamada a [roll] devuelve unos milisegundos nuevos.
 * Así cada paso de trabajo simulado cuesta un tiempo distinto.
 */
sealed interface DelayRoll {

    /** Devuelve los milisegundos de esta tirada (nunca menos de [MIN_MS]). */
    fun roll(): Long

    /**
     * Distribución uniforme: cualquier valor de `[mean - dev, mean + dev]` es igual de probable.
     * Ojo: [dev] es el semiancho del intervalo, no la desviación típica
     * (la std de una uniforme es `dev / √3`).
     */
    class Uniform(
        private val mean: Long,
        private val dev: Long,
        seed: Long? = null,
    ) : DelayRoll {
        private val random = seed?.let { Random(it) } ?: Random()

        override fun roll(): Long =
            (mean - dev + random.nextDouble() * 2 * dev).toLong().coerceAtLeast(MIN_MS)
    }

    /**
     * Distribución normal (campana de Gauss) con media [mean] y desviación típica [std].
     * Como la normal puede dar valores negativos, se recorta a [MIN_MS].
     */
    class Normal(
        private val mean: Long,
        private val std: Long,
        seed: Long? = null,
    ) : DelayRoll {
        private val random = seed?.let { Random(it) } ?: Random()

        override fun roll(): Long =
            (mean + random.nextGaussian() * std).toLong().coerceAtLeast(MIN_MS)
    }

    companion object {
        const val MIN_MS = 10L
    }
}
