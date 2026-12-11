package com.example.lemonade

import kotlin.random.Random

/**
 * Lógica de la app separada de la UI para poder probarla con pruebas unitarias.
 * Paso 1: árbol, 2: exprimir limón, 3: limonada, 4: vaso vacío.
 */
data class LemonadeState(
    val step: Int = 1,
    val squeezeCount: Int = 0
)

fun LemonadeState.onTap(random: Random = Random.Default): LemonadeState = when (step) {
    // Al elegir un limón se decide al azar cuántas veces hay que exprimirlo (2 a 4)
    1 -> LemonadeState(step = 2, squeezeCount = random.nextInt(2, 5))
    2 -> if (squeezeCount - 1 <= 0) LemonadeState(step = 3) else copy(squeezeCount = squeezeCount - 1)
    3 -> LemonadeState(step = 4)
    else -> LemonadeState(step = 1)
}
