package com.alexzh.moodtracker.screenshottests.dropshots

import androidx.activity.compose.setContent
import com.alexzh.designsystem.core.theme.AppTheme
import com.alexzh.moodtracker.common.ui.model.ActionCategoryItem
import com.alexzh.moodtracker.common.ui.model.ActionItem
import com.alexzh.moodtracker.core.domain.model.IconShape
import com.alexzh.moodtracker.home.edit.mood.EditMoodScreenContent
import com.alexzh.moodtracker.home.edit.mood.EditMoodScreenUiState
import com.alexzh.moodtracker.home.edit.mood.SelectableActionCategories
import com.alexzh.moodtracker.home.edit.mood.SelectableMoodItems
import com.alexzh.screenshottests.common.deviceConfigSuffix
import com.dropbox.dropshots.Dropshots
import org.junit.Rule
import org.junit.Test
import sergio.sastre.uitesting.utils.activityscenario.ActivityScenarioForComposableRule
import sergio.sastre.uitesting.utils.activityscenario.ComposableConfigItem
import sergio.sastre.uitesting.utils.common.FontSize
import sergio.sastre.uitesting.utils.common.Orientation
import sergio.sastre.uitesting.utils.common.UiMode
import java.time.LocalDate
import java.time.LocalTime

class EditMoodScreenUsingAndroidUiTestingUtilsScreenshotTests {

    companion object {
        const val FILE_PATH = "feature-home/AndroidUiTestingUtils"
    }

    @get:Rule
    val dropshots = Dropshots()

    @get:Rule
    val activityScenarioForComposableRule = ActivityScenarioForComposableRule(
        config = ComposableConfigItem(
            locale = "en",
            orientation = Orientation.LANDSCAPE,
            fontSize = FontSize.LARGE,
            uiMode = UiMode.NIGHT
        )
    )

    @Test
    fun editMoodScreen_success_landscape_largeFontSize_english_dark() {
        activityScenarioForComposableRule
            .activityScenario
            .onActivity {
                it.setContent {
                    val uiState = EditMoodScreenUiState(
                        isNewMood = true,
                        moodItems = SelectableMoodItems(
                            selectedMood = null
                        ),
                        actionCategoryItems = SelectableActionCategories(
                            userActivityCategory = sampleCategories
                        ),
                        selectedDate = LocalDate.of(2025, 1, 1),
                        selectedTime = LocalTime.of(12, 15),
                        iconShape = IconShape.CIRCLE
                    )

                    AppTheme {
                        EditMoodScreenContent(
                            uiState = uiState,
                            onMoodChange = { _ -> },
                            onNoteChange = { _ -> },
                            onActionChange = { _ -> },
                            onDateChange = { _ -> },
                            onTimeChange = { _ -> },
                            onPhotoChange = { _ -> },
                            onSave = { },
                            onNavigateToActionCategories = { },
                            onNavigateUp = { }
                        )
                    }
                }
            }

        dropshots.assertSnapshot(
            view = activityScenarioForComposableRule.composeView,
            name = "editMoodScreen_success_landscape_largeFontSize_dark_${deviceConfigSuffix()}",
            filePath = FILE_PATH
        )
    }

    private val sampleCategories = mapOf(
        ActionCategoryItem(id = 1L, name = "Physical Activity") to listOf(
            ActionItem(id = 1L, name = "Running"),
            ActionItem(id = 2L, name = "Walking"),
            ActionItem(id = 3L, name = "Exercising")
        ),
        ActionCategoryItem(id = 2L, name = "Productivity") to listOf(
            ActionItem(id = 4L, name = "Meeting"),
            ActionItem(id = 5L, name = "Commuting")
        )
    )
}