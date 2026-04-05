package com.kirabium.relayance

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent
import androidx.test.espresso.intent.matcher.IntentMatchers.hasExtra
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.kirabium.relayance.ui.activity.DetailActivity
import com.kirabium.relayance.ui.activity.MainActivity
import com.kirabium.relayance.ui.adapter.CustomerAdapter
import androidx.test.espresso.intent.Intents.intended
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CustomerNavigationTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Before
    fun setUp() {
        // Intents.init() démarre l'intercepteur d'Intents
        // À partir d'ici, tous les Intents lancés par l'app sont capturés
        // et peuvent être vérifiés avec intended(...)
        Intents.init()
    }

    @After
    fun tearDown() {
        // Intents.release() arrête l'intercepteur après chaque test
        // Important : sans ça, le test suivant planterait car l'intercepteur
        // serait déjà démarré
        Intents.release()
    }

    @Test
    fun clicking_first_customer_launches_detail_with_correct_id() {
        // RecyclerViewActions.actionOnItemAtPosition permet de cibler
        // un item précis dans la liste (index 0 = Alice Wonderland, id=1)
        onView(withId(R.id.customerRecyclerView))
            .perform(
                RecyclerViewActions.actionOnItemAtPosition<CustomerAdapter.CustomerViewHolder>(
                    0, click()
                )
            )

        // On vérifie que l'Intent lancé cible bien DetailActivity
        intended(hasComponent(DetailActivity::class.java.name))

        // Et qu'il transporte bien l'id 1 (Alice Wonderland)
        // EXTRA_CUSTOMER_ID est la constante définie dans DetailActivity
        intended(hasExtra(DetailActivity.EXTRA_CUSTOMER_ID, 1))
    }
}