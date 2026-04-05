package com.kirabium.relayance

import com.kirabium.relayance.extension.DateExt.Companion.toHumanDate
import org.junit.Assert.assertEquals
import org.junit.Test
import java.util.Calendar

class DateExtTest {

    // ───────────────────────────────────────────────
    // Tests de toHumanDate()
    //
    // On construit une date avec Calendar,
    // puis on vérifie que le résultat est le bon texte.
    // ───────────────────────────────────────────────

    @Test
    fun `toHumanDate formate correctement une date classique`() {
        val date = Calendar.getInstance().apply {
            set(2024, Calendar.JANUARY, 15) // 15 janvier 2024
        }.time

        val result = date.toHumanDate()

        assertEquals("15/01/2024", result)
    }

    @Test
    fun `toHumanDate ajoute un zero devant les jours et mois inferieurs a 10`() {
        val date = Calendar.getInstance().apply {
            set(2023, Calendar.MARCH, 5) // 5 mars 2023
        }.time

        val result = date.toHumanDate()

        assertEquals("05/03/2023", result)
    }

    @Test
    fun `toHumanDate formate correctement le 31 decembre`() {
        val date = Calendar.getInstance().apply {
            set(2022, Calendar.DECEMBER, 31)
        }.time

        val result = date.toHumanDate()

        assertEquals("31/12/2022", result)
    }
}