package net.iessochoa.sergiocontreras.coroutinesdemo.domain

import net.iessochoa.sergiocontreras.coroutinesdemo.domain.model.SqrtResult
import kotlin.math.sqrt

/** Lógica pura, sin Android ni estado: fácil de testear con JUnit. */
object PrimeMath {

    fun isPrime(n: Int): Boolean {
        if (n < 2) return false
        var i = 2
        while (i * i <= n) {
            if (n % i == 0) return false
            i++
        }
        return true
    }

    fun sqrtOf(prime: Int): SqrtResult = SqrtResult(prime, sqrt(prime.toDouble()))
}
