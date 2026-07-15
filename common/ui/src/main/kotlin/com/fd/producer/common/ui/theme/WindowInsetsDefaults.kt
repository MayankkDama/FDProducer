package com.fd.producer.common.ui.theme

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalLayoutDirection

/**
 * Shared [WindowInsets] definitions for consistent edge-to-edge handling across the app.
 *
 * Ownership model:
 * - [bottomBarScaffold]: main bottom-bar host only (navigation bars).
 * - [nestedScaffold]: child scaffolds under the bottom bar (top + horizontal only).
 * - [contentPaddingForNestedScaffold]: scroll content that uses `.padding(paddingValues)` without a
 *   scaffold [androidx.compose.material3.Scaffold] bottom bar slot.
 *
 * Avoid applying [safeDrawing] to centered form screens when it causes keyboard-driven layout
 * jumps in combination with [androidx.compose.foundation.layout.imePadding] or bottom inset
 * changes.
 */
object WindowInsetsDefaults {
    /** Full safe-drawing insets for standalone screens outside the main bottom bar. */
    val safeDrawing: WindowInsets
        @Composable get() = WindowInsets.safeDrawing

    /**
     * Navigation-bar insets for the main bottom bar scaffold.
     * Status-bar inset ownership stays with nested child scaffolds.
     */
    val bottomBarScaffold: WindowInsets
        @Composable get() = WindowInsets.navigationBars

    /**
     * Top and horizontal safe-drawing insets for scaffolds nested inside the main bottom bar.
     * Bottom navigation inset ownership stays with the parent scaffold.
     */
    val nestedScaffold: WindowInsets
        @Composable get() = WindowInsets.safeDrawing.only(
            WindowInsetsSides.Top + WindowInsetsSides.Horizontal,
        )

    /**
     * Content padding for scrollable screens hosted inside the main bottom bar.
     *
     * Use when the scaffold has [nestedScaffold] and scroll content applies `.padding(paddingValues)`
     * without its own scaffold `bottomBar`. Do **not** use on screens that already declare their
     * own scaffold bottom bar; those should keep `.padding(paddingValues)` as-is.
     */
    @Composable
    fun contentPaddingForNestedScaffold(scaffoldPadding: PaddingValues): PaddingValues {
        val layoutDirection = LocalLayoutDirection.current
        val navigationBarPadding = WindowInsets.navigationBars.asPaddingValues()
        return PaddingValues(
            top = scaffoldPadding.calculateTopPadding(),
            start = scaffoldPadding.calculateStartPadding(layoutDirection),
            end = scaffoldPadding.calculateEndPadding(layoutDirection),
            bottom = navigationBarPadding.calculateBottomPadding(),
        )
    }
}
