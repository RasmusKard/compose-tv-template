package com.example.tv.ui.details

import android.content.Context
import androidx.compose.ui.input.InputMode
import androidx.compose.ui.test.ComposeUiTestConfig
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.tv.R
import com.example.tv.data.CatalogItem
import com.example.tv.data.ItemId
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class DetailsScreenTest {
  @get:Rule
  val composeTestRule = createComposeRule(ComposeUiTestConfig(inputMode = InputMode.Keyboard))

  private val item = CatalogItem(ItemId("1"), "Title 1", "https://example.com/1.jpg")

  @Test
  fun `shows the item title`() {
    composeTestRule.setContent { DetailsScreen(DetailsUiState.Success(item)) }

    composeTestRule.onNodeWithText(item.title).assertIsDisplayed()
  }

  @Test
  fun `tells the user when the item is gone`() {
    composeTestRule.setContent { DetailsScreen(DetailsUiState.NotFound) }

    composeTestRule.onNodeWithText(string(R.string.item_not_found)).assertIsDisplayed()
  }

  private fun string(id: Int): String =
      ApplicationProvider.getApplicationContext<Context>().getString(id)
}
