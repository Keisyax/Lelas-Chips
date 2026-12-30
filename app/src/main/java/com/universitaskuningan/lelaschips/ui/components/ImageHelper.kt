package com.universitaskuningan.lelaschips.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.universitaskuningan.lelaschips.R

@Composable
fun getDrawableIdByName(name: String): Int {
    val context = LocalContext.current
    val resId = context.resources.getIdentifier(name, "drawable", context.packageName)
    return if (resId != 0) resId else R.drawable.ic_launcher_foreground
}