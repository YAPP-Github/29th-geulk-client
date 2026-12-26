// Copyright $YEAR team-nodelayjiyeon
// SPDX-License-Identifier: Beerware
package geulk.uikit

import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle

@Composable public fun GeulkText(
  text: String,
  modifier: Modifier = Modifier,
) {
  BasicText(
    text = "$text from uikit.",
    modifier = modifier,
    style = TextStyle(color = Color.White),
  )
}