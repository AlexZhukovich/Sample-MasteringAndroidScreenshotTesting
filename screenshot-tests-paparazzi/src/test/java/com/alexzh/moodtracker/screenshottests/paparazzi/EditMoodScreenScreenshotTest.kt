package com.alexzh.moodtracker.screenshottests.paparazzi

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalInspectionMode
import app.cash.paparazzi.DeviceConfig
import app.cash.paparazzi.Paparazzi
import com.alexzh.designsystem.core.theme.AppTheme
import com.alexzh.moodtracker.common.ui.model.ActionCategoryItem
import com.alexzh.moodtracker.common.ui.model.ActionItem
import com.alexzh.moodtracker.core.domain.model.IconShape
import com.alexzh.moodtracker.home.edit.mood.EditMoodScreenContent
import com.alexzh.moodtracker.home.edit.mood.EditMoodScreenUiState
import com.alexzh.moodtracker.home.edit.mood.SelectableActionCategories
import com.alexzh.moodtracker.home.edit.mood.SelectableMoodItems
import com.android.resources.NightMode
import com.android.resources.ScreenOrientation
import org.junit.Rule
import org.junit.Test
import java.time.LocalDate
import java.time.LocalTime

class EditMoodScreenScreenshotTest {

    @get:Rule
    val paparazzi = Paparazzi(
        deviceConfig = DeviceConfig.PIXEL_4.copy(
            orientation = ScreenOrientation.LANDSCAPE,
            locale = "en",
            fontScale = 1.15f,
            nightMode = NightMode.NIGHT
        )
    )

    @Test
    fun editMoodScreen_success_landscape_largeFontSize_english() {
        paparazzi.snapshot {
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

            CompositionLocalProvider(LocalInspectionMode provides true) {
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