package com.kirabium.relayance

import android.content.Intent
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.kirabium.relayance.ui.activity.DetailActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CustomerDetailTest {

    // createEmptyComposeRule : règle Compose sans Activity pré-lancée
    // On lance l'Activity manuellement dans @Before pour pouvoir
    // passer un Intent personnalisé avec l'id d'Alice
    @get:Rule
    val composeTestRule = createEmptyComposeRule()

    private fun launchDetailActivityWithId(customerId: Int) {
        val intent = Intent(
            ApplicationProvider.getApplicationContext(),
            DetailActivity::class.java
        ).apply {
            putExtra(DetailActivity.EXTRA_CUSTOMER_ID, customerId)
        }
        ActivityScenario.launch<DetailActivity>(intent)
    }

    @Test
    fun detail_displays_alice_name_and_email() {
        launchDetailActivityWithId(1) // Alice Wonderland, id = 1

        // onNodeWithText recherche un nœud Compose dont le texte
        // correspond exactement — assertIsDisplayed vérifie qu'il est visible
        composeTestRule.onNodeWithText("Alice Wonderland").assertIsDisplayed()
        composeTestRule.onNodeWithText("alice@example.com").assertIsDisplayed()
    }

    @Test
    fun detail_does_not_show_new_ribbon_for_alice_created_12_months_ago() {
        launchDetailActivityWithId(1)

        // onAllNodesWithText retourne une liste de nœuds
        // Si elle est vide, c'est que "New" n'existe pas dans l'écran — ce qu'on veut vérifier
        val nodes = composeTestRule.onAllNodesWithText("New").fetchSemanticsNodes()
        assert(nodes.isEmpty())
    }
}