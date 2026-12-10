package net.iessochoa.sergiocontreras.coroutinesdemo.domain.model

/** Lo que viaja por la cola entre productor y consumidor. */
sealed interface Tile {
    data class Prime(val value: Int) : Tile
    data object End : Tile          // tile especial: "ya no hay más primos"
}

/** Tile ya procesada: la que aparece en la columna 2. */
data class SqrtResult(val prime: Int, val sqrt: Double)
