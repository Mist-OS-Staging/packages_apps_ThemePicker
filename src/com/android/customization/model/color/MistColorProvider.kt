/*
 * SPDX-FileCopyrightText: DerpFest AOSP
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.customization.model.color

import android.content.Context
import android.graphics.Color
import com.android.customization.model.ResourceConstants
import com.android.customization.model.color.ColorOptionsProvider.COLOR_SOURCE_PRESET
import com.android.customization.picker.color.shared.model.ColorType
import com.android.systemui.monet.ColorScheme
import com.android.systemui.monet.Style
import com.android.themepicker.R

class MistColorProvider(private val context: Context) {
    fun getMistColors(): List<ColorOptionImpl> {
        val colors = mutableListOf<ColorOptionImpl>()
        
        // Get Mist colors from resources
        val colorMap = listOf(
            Pair(R.color.mist_vader_red, "Vader Red"),
            Pair(R.color.mist_ocean_blue, "Ocean Blue"),
            Pair(R.color.mist_forest_green, "Forest Green"),
            Pair(R.color.mist_sunset_orange, "Sunset Orange"),
            Pair(R.color.mist_purple_haze, "Purple Haze"),
            Pair(R.color.mist_teal_dream, "Teal Dream"),
            Pair(R.color.mist_golden_hour, "Golden Hour"),
            Pair(R.color.mist_midnight_blue, "Midnight Blue"),
            Pair(R.color.mist_rose_gold, "Rose Gold"),
            Pair(R.color.mist_emerald_city, "Emerald City"),
            Pair(R.color.mist_crimson_tide, "Crimson Tide"),
            Pair(R.color.mist_azure_sky, "Azure Sky")
        )

        // Create color options for each Mist color
        colorMap.forEachIndexed { index, (colorRes, name) ->
            val color = context.resources.getColor(colorRes, context.theme)
            val builder = ColorOptionImpl.Builder()
            builder.title = name
            builder.seedColor = color
            builder.source = COLOR_SOURCE_PRESET
            builder.type = ColorType.MIST_COLOR
            builder.style = Style.VIBRANT
            builder.index = index + 1

            // Set light and dark theme colors
            val lightColorScheme = ColorScheme(color, /* darkTheme= */ false, Style.VIBRANT)
            val darkColorScheme = ColorScheme(color, /* darkTheme= */ true, Style.VIBRANT)
            
            builder.lightColors = getLightColorPreview(lightColorScheme)
            builder.darkColors = getDarkColorPreview(darkColorScheme)

            // Add overlay packages
            builder.addOverlayPackage(ResourceConstants.OVERLAY_CATEGORY_COLOR, toColorString(color))
            builder.addOverlayPackage(ResourceConstants.OVERLAY_CATEGORY_SYSTEM_PALETTE, toColorString(color))

            colors.add(builder.build())
        }

        return colors
    }

    private fun getLightColorPreview(colorScheme: ColorScheme): IntArray {
        return intArrayOf(
            colorScheme.accentColor,
            colorScheme.accentColor,
            colorScheme.accentColor,
            colorScheme.accentColor
        )
    }

    private fun getDarkColorPreview(colorScheme: ColorScheme): IntArray {
        return intArrayOf(
            colorScheme.accentColor,
            colorScheme.accentColor,
            colorScheme.accentColor,
            colorScheme.accentColor
        )
    }

    private fun toColorString(color: Int): String {
        return String.format("#%08X", color)
    }
}
