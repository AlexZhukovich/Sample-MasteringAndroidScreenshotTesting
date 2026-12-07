package com.alexzh.moodtracker.screenshottests.dropshots

import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.alexzh.designsystem.core.theme.AppTheme
import com.alexzh.moodtracker.core.domain.model.IconShape
import com.alexzh.moodtracker.statistics.ActionImpactChartData
import com.alexzh.moodtracker.statistics.AverageDailyMoodChartData
import com.alexzh.moodtracker.statistics.SelectedDateRangeData
import com.alexzh.moodtracker.statistics.StatisticsScreenContent
import com.alexzh.moodtracker.statistics.StatisticsScreenUiState
import com.alexzh.moodtracker.statistics.components.chart.ChartDataItem
import com.alexzh.screenshottests.common.deviceConfigSuffix
import com.dropbox.dropshots.Dropshots
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.time.LocalDate

@RunWith(AndroidJUnit4::class)
class StatisticsScreenScreenshotTest {
    companion object Companion {
        const val FILE_PATH = "feature-statistics"
    }

    @get:Rule(order = 0)
    val dropshots = Dropshots()

    @get:Rule(order = 1)
    val composeTestRule = createComposeRule()

    @Test
    fun statisticsScreen_Empty() {
        val uiState = StatisticsScreenUiState(
            isLoading = false,
            selectedDateRange = SelectedDateRangeData(
                startDate = LocalDate.of(2025, 8, 1),
                endDate = LocalDate.of(2025, 8, 31)
            ),
            averageDailyMoodChartData = AverageDailyMoodChartData(),
            actionImpactChartData = ActionImpactChartData(),
            iconShape = IconShape.CIRCLE
        )

        composeTestRule.setContent {
            AppTheme {
                StatisticsScreenContent(
                    uiState = uiState,
                    onNavigateToHome = { },
                    onPreviousMonth = { },
                    onNextMonth = { },
                    onNavigateToSettings = { }
                )
            }
        }

        dropshots.assertSnapshot(
            bitmap = composeTestRule.onRoot().captureToImage().asAndroidBitmap(),
            name = "statisticsScreen_Empty_${deviceConfigSuffix()}",
            filePath = FILE_PATH
        )
    }

    @Test
    fun statisticsScreen_Empty_AfterOneSecond() {
        val uiState = StatisticsScreenUiState(
            isLoading = false,
            selectedDateRange = SelectedDateRangeData(
                startDate = LocalDate.of(2025, 8, 1),
                endDate = LocalDate.of(2025, 8, 31)
            ),
            averageDailyMoodChartData = AverageDailyMoodChartData(),
            actionImpactChartData = ActionImpactChartData(),
            iconShape = IconShape.CIRCLE
        )

        composeTestRule.mainClock.autoAdvance = false
        composeTestRule.setContent {
            AppTheme {
                StatisticsScreenContent(
                    uiState = uiState,
                    onNavigateToHome = { },
                    onPreviousMonth = { },
                    onNextMonth = { },
                    onNavigateToSettings = { }
                )
            }
        }

        composeTestRule.mainClock.advanceTimeBy(1000)
        dropshots.assertSnapshot(
            bitmap = composeTestRule.onRoot().captureToImage().asAndroidBitmap(),
            name = "statisticsScreen_Empty_AfterOneSecond_${deviceConfigSuffix()}",
            filePath = FILE_PATH
        )
    }

    @Test
    fun statisticsScreen_Success() {
        val uiState = StatisticsScreenUiState(
            isLoading = false,
            selectedDateRange = SelectedDateRangeData(
                startDate = LocalDate.of(2025, 8, 1),
                endDate = LocalDate.of(2025, 8, 31)
            ),
            averageDailyMoodChartData = AverageDailyMoodChartData(
                data = sampleAverageDailyMoodData,
                scrollPosition = 10
            ),
            actionImpactChartData = ActionImpactChartData(
                positiveImpact = samplePositiveImpactData,
                negativeImpact = sampleNegativeImpactData
            ),
            iconShape = IconShape.CIRCLE
        )

        composeTestRule.setContent {
            AppTheme {
                StatisticsScreenContent(
                    uiState = uiState,
                    onNavigateToHome = { },
                    onPreviousMonth = { },
                    onNextMonth = { },
                    onNavigateToSettings = { }
                )
            }
        }

        dropshots.assertSnapshot(
            bitmap = composeTestRule.onRoot().captureToImage().asAndroidBitmap(),
            name = "statisticsScreen_Success_${deviceConfigSuffix()}",
            filePath = FILE_PATH
        )
    }

    private val sampleAverageDailyMoodData = listOf(
        ChartDataItem(label = "1", value = 3.5f),
        ChartDataItem(label = "2", value = 2.0f),
        ChartDataItem(label = "3", value = 4.5f),
        ChartDataItem(label = "4", value = 3.0f),
        ChartDataItem(label = "5", value = 3.0f),
        ChartDataItem(label = "6", value = 4.0f),
        ChartDataItem(label = "7", value = 4.5f),
        ChartDataItem(label = "8", value = 2.5f),
        ChartDataItem(label = "9", value = 4.0f),
        ChartDataItem(label = "10", value = 3.5f),
        ChartDataItem(label = "11", value = 2.0f),
        ChartDataItem(label = "12", value = 4.5f),
        ChartDataItem(label = "13", value = 2.0f),
        ChartDataItem(label = "14", value = 4.5f),
        ChartDataItem(label = "15", value = 3.0f),
        ChartDataItem(label = "16", value = 3.5f),
        ChartDataItem(label = "17", value = 2.0f),
        ChartDataItem(label = "18", value = 4.5f),
        ChartDataItem(label = "19", value = 2.5f),
        ChartDataItem(label = "20", value = 4.0f),
        ChartDataItem(label = "21", value = 4.5f),
        ChartDataItem(label = "22", value = 3.0f),
        ChartDataItem(label = "23", value = 3.0f),
        ChartDataItem(label = "24", value = 5.0f),
        ChartDataItem(label = "25", value = 3.5f),
        ChartDataItem(label = "26", value = 2.0f),
        ChartDataItem(label = "27", value = 3.5f),
        ChartDataItem(label = "28", value = 4.0f),
        ChartDataItem(label = "29", value = 4.5f),
        ChartDataItem(label = "30", value = 3.5f),
        ChartDataItem(label = "31", value = 2.7f)
    )

    private val samplePositiveImpactData = listOf(
        ChartDataItem(label = "Meeting", value = 4.75f),
        ChartDataItem(label = "Listening to music", value = 4.0f),
        ChartDataItem(label = "Drawing", value = 3.8f),
        ChartDataItem(label = "Watching movies", value = 3.6f)
    )

    private val sampleNegativeImpactData = listOf(
        ChartDataItem(label = "Family time", value = 3.2f),
        ChartDataItem(label = "Reading", value = 2.75f),
        ChartDataItem(label = "Party time", value = 2.75f),
        ChartDataItem(label = "Exercising", value = 2.5f),
        ChartDataItem(label = "Walking", value = 2.3f)
    )
}