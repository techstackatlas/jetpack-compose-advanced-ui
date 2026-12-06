package com.techstackatlas.composeui.catalog

import androidx.compose.runtime.Composable

/**
 * One sample from components/: [id] is "category/component/variant", the same id the catalog and screenshots use.
 * [window] is true when the sample opens its own window (a dialog or bottom sheet): its screenshot is of that window.
 * [screen] is true for a project: a whole screen, drawn edge to edge at a phone's size.
 */
data class Sample(
    val id: String,
    val category: String,
    val title: String,
    val window: Boolean = false,
    val screen: Boolean = false,
    val content: @Composable () -> Unit,
) {
    fun inWindow(): Sample = copy(window = true)

    fun asScreen(): Sample = copy(screen = true)
}
