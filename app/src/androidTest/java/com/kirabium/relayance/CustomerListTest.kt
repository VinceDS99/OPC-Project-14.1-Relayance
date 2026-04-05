package com.kirabium.relayance

import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.kirabium.relayance.ui.activity.MainActivity
import com.kirabium.relayance.util.RecyclerViewItemCountAssertion
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CustomerListTest {

    // ActivityScenarioRule lance MainActivity avant chaque test
    // et la ferme proprement après — chaque test repart d'un état neuf
    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun customerList_displays_5_customers_at_startup() {
        // On cible le RecyclerView par son id XML
        // puis on utilise RecyclerViewItemCountAssertion (déjà fournie dans le projet)
        // pour vérifier que l'adapter contient exactement 5 éléments
        onView(withId(R.id.customerRecyclerView))
            .check(RecyclerViewItemCountAssertion.withItemCount(5))
    }
}