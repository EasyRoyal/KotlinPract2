package ru.mirea.belenkov.module2

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class WaterTrackerTest {
    @get:Rule val compose = createComposeRule()

    @Before
    fun showTracker() {
        compose.setContent { MaterialTheme { WaterTracker() } }
    }

    @Test
    fun addButtonIncreasesWaterBy250() {
        val add = compose.onNodeWithText("+250 мл")
        add.assertIsDisplayed().assertHasClickAction()
        compose.onNodeWithTag("waterCount").assertTextEquals("100 мл")
        add.performClick()
        compose.onNodeWithTag("waterCount").assertTextEquals("350 мл")
        add.performClick()
        compose.onNodeWithTag("waterCount").assertTextEquals("600 мл")
    }

    @Test
    fun finishDayResetsWater() {
        compose.onNodeWithText("+250 мл").performClick()
        compose.onNodeWithText("Завершить день")
            .assertIsDisplayed().assertHasClickAction().performClick()
        compose.onNodeWithTag("waterCount").assertTextEquals("0 мл")
    }

    @Test
    fun streakIncreasesAndResets() {
        val days = compose.onNodeWithTag("consecutiveDays")
        val add = compose.onNodeWithText("+250 мл")
        val finish = compose.onNodeWithText("Завершить день")
        days.assertIsDisplayed().assertTextEquals("Дней подряд (1500 мл и больше): 0")
        finish.performClick()
        repeat(2) { day ->
            repeat(6) { add.performClick() }
            compose.onNodeWithTag("waterCount").assertTextEquals("1500 мл")
            finish.performClick()
            days.assertTextEquals("Дней подряд (1500 мл и больше): ${day + 1}")
        }
        repeat(5) { add.performClick() }
        compose.onNodeWithTag("waterCount").assertTextEquals("1250 мл")
        finish.performClick()
        compose.onNodeWithTag("waterCount").assertTextEquals("0 мл")
        days.assertTextEquals("Дней подряд (1500 мл и больше): 0")
    }
}
