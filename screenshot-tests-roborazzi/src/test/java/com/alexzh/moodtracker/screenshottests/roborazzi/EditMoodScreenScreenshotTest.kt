package com.alexzh.moodtracker.screenshottests.roborazzi

import android.content.res.Configuration
import com.alexzh.designsystem.core.theme.AppTheme
import com.alexzh.moodtracker.common.ui.model.ActionCategoryItem
import com.alexzh.moodtracker.common.ui.model.ActionItem
import com.alexzh.moodtracker.core.domain.model.IconShape
import com.alexzh.moodtracker.home.edit.mood.EditMoodScreenContent
import com.alexzh.moodtracker.home.edit.mood.EditMoodScreenUiState
import com.alexzh.moodtracker.home.edit.mood.SelectableActionCategories
import com.alexzh.moodtracker.home.edit.mood.SelectableMoodItems
import com.github.takahirom.roborazzi.ExperimentalRoborazziApi
import com.github.takahirom.roborazzi.RobolectricDeviceQualifiers
import com.github.takahirom.roborazzi.RoborazziComposeOptions
import com.github.takahirom.roborazzi.captureRoboImage
import com.github.takahirom.roborazzi.fontScale
import com.github.takahirom.roborazzi.locale
import com.github.takahirom.roborazzi.uiMode
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.time.LocalDate
import java.time.LocalTime

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = RobolectricDeviceQualifiers.Pixel4, sdk = [33])
class EditMoodScreenScreenshotTest {

    @OptIn(ExperimentalRoborazziApi::class)
    @Test
    @Config(qualifiers = "+land")
    fun editMoodScreen_success_landscape_largeFontSize_english() {
        captureRoboImage(
            roborazziComposeOptions = RoborazziComposeOptions.Builder()
                .fontScale(1.15f)
                .uiMode(Configuration.UI_MODE_NIGHT_YES)
                .locale("en")
                .build()
        ) {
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

    private val sampleCategories = mapOf(
        ActionCategoryItem(id = 1L, name = "Physical Activity") to listOf(
            ActionItem(id = 1L, name = "Running"),
            ActionItem(id = 2L, name = "Walking"),
            ActionItem(id = 3L, name = "Exercising")
        ),
        ActionCategoryItem(id = 2L, name = "Productivity") to listOf(
            ActionItem(id = 4L, name = "Meeting"),
            ActionItem(id = 5L, name = "Commuting"),
        )
    )
}