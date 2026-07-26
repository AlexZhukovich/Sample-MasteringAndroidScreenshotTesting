package com.alexzh.moodtracker.screenshottests.composepreview

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.alexzh.designsystem.core.theme.AppTheme
import com.alexzh.moodtracker.common.ui.model.ActionCategoryItem
import com.alexzh.moodtracker.common.ui.model.ActionItem
import com.alexzh.moodtracker.core.domain.model.IconShape
import com.alexzh.moodtracker.home.edit.mood.EditMoodScreenContent
import com.alexzh.moodtracker.home.edit.mood.EditMoodScreenUiState
import com.alexzh.moodtracker.home.edit.mood.SelectableActionCategories
import com.alexzh.moodtracker.home.edit.mood.SelectableMoodItems
import com.android.tools.screenshot.PreviewTest
import java.time.LocalDate
import java.time.LocalTime

class EditMoodScreenScreenshotTest {

    @PreviewTest
    @Preview(
        fontScale = 1.15f,
        uiMode = Configuration.UI_MODE_NIGHT_YES,
        locale = "en",
        device = "spec:width=411dp,height=891dp,orientation=landscape"
    )
    @Composable
    fun EditMoodScreen_Success_Landscape_LargeFontSize_English() {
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