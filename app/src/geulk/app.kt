// Copyright $YEAR team-nodelayjiyeon
// SPDX-License-Identifier: Beerware
package geulk

import kotlin.time.Duration.Companion.seconds
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import geulk.datasource.testGet
import geulk.uikit.GeulkText
import kotlinx.coroutines.delay

@Composable public fun App() {
  val text by produceState(initialValue = "Loading...") {
    delay(2.seconds)
    value = Int.testGet()
  }

  Column(modifier = Modifier.fillMaxSize()) {
    AsyncImage(
      modifier = Modifier
        .weight(1f)
        .align(CenterHorizontally),
      model = "https://img.magnific.com/free-photo/portrait-beautiful-purebred-pussycat-with-shorthair-orange-collar-neck-sitting-floor-reacting-camera-flash-scared-looking-light-indoor_8353-12551.jpg",
      contentDescription = null,
    )
    SelectionContainer(modifier = Modifier.weight(1f)) {
      GeulkText(
        modifier = Modifier
          .fillMaxSize()
          .background(color = Color.Green)
          .wrapContentSize()
          .background(color = Color.Blue)
          .padding(all = 30.dp),
        text = text,
      )
    }
  }
}