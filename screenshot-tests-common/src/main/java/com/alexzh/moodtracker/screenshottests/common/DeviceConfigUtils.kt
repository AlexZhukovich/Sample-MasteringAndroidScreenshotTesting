package com.alexzh.moodtracker.screenshottests.common

import androidx.test.platform.app.InstrumentationRegistry
import androidx.window.layout.WindowMetricsCalculator

fun deviceConfigSuffix(): String {
    val context = InstrumentationRegistry.getInstrumentation().targetContext
    val density = context.resources.displayMetrics.density
    val windowMetrics = WindowMetricsCalculator.getOrCreate()
        .computeMaximumWindowMetrics(context)
    val widthDp = (windowMetrics.bounds.width() / density).toInt()
    val heightDp = (windowMetrics.bounds.height() / density).toInt()
    val locale = context.resources.configuration.locales[0].toLanguageTag()
    return "${widthDp}x${heightDp}_$locale"
}