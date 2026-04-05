package com.kirabium.relayance

import com.kirabium.relayance.data.DummyData
import com.kirabium.relayance.domain.model.Customer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Calendar
import java.util.Date

class CustomerTest {

    // ───────────────────────────────────────────────
    // Tests de isNewCustomer()
    //
    // Rappel de la logique : un client est "nouveau" si
    // sa date de création est dans les 3 derniers mois
    // ───────────────────────────────────────────────

    @Test
    fun `isNewCustomer renvoie true quand le client est cree aujourd hui`() {
        val customer = Customer(1, "Alice", "alice@test.com", Date())
        assertTrue(customer.isNewCustomer())
    }

    @Test
    fun `isNewCustomer renvoie true quand le client est cree il y a 2 mois`() {
        val date = Calendar.getInstance().apply {
            add(Calendar.MONTH, -2)
        }.time
        val customer = Customer(2, "Bob", "bob@test.com", date)
        assertTrue(customer.isNewCustomer())
    }

    @Test
    fun `isNewCustomer renvoie false quand le client est cree il y a 4 mois`() {
        val date = Calendar.getInstance().apply {
            add(Calendar.MONTH, -4)
        }.time
        val customer = Customer(3, "Charlie", "charlie@test.com", date)
        assertFalse(customer.isNewCustomer())
    }

    @Test
    fun `isNewCustomer renvoie false quand le client est cree il y a 1 an`() {
        val date = Calendar.getInstance().apply {
            add(Calendar.MONTH, -12)
        }.time
        val customer = Customer(4, "Diana", "diana@test.com", date)
        assertFalse(customer.isNewCustomer())
    }

    // ───────────────────────────────────────────────
    // Tests de generateDate()
    //
    // generateDate(n) doit retourner une date
    // correspondant à "aujourd'hui moins n mois".
    // On compare mois et année (pas les secondes).
    // ───────────────────────────────────────────────

    @Test
    fun `generateDate avec 0 mois retourne une date dans le mois actuel`() {
        val result = Calendar.getInstance().apply {
            time = DummyData.generateDate(0)
        }
        val now = Calendar.getInstance()

        assertEquals(now.get(Calendar.YEAR), result.get(Calendar.YEAR))
        assertEquals(now.get(Calendar.MONTH), result.get(Calendar.MONTH))
    }

    @Test
    fun `generateDate avec 6 mois retourne une date d il y a 6 mois`() {
        val result = Calendar.getInstance().apply {
            time = DummyData.generateDate(6)
        }
        val expected = Calendar.getInstance().apply {
            add(Calendar.MONTH, -6)
        }

        assertEquals(expected.get(Calendar.YEAR), result.get(Calendar.YEAR))
        assertEquals(expected.get(Calendar.MONTH), result.get(Calendar.MONTH))
    }
}