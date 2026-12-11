package com.example.lemonade

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class LemonadeStateTest {

    @Test
    fun tocarArbol_pasaAExprimirConDeDosACuatroToques() {
        repeat(200) { seed ->
            val s = LemonadeState(step = 1).onTap(Random(seed))
            assertEquals(2, s.step)
            assertTrue(s.squeezeCount in 2..4)
        }
    }

    @Test
    fun exprimir_necesitaExactamenteLosToquesSorteados() {
        var s = LemonadeState(step = 2, squeezeCount = 3)
        s = s.onTap(); assertEquals(2, s.step)
        s = s.onTap(); assertEquals(2, s.step)
        s = s.onTap(); assertEquals(3, s.step)
    }

    @Test
    fun cicloCompleto_vuelveAlArbol() {
        assertEquals(4, LemonadeState(step = 3).onTap().step)
        assertEquals(1, LemonadeState(step = 4).onTap().step)
    }
}
