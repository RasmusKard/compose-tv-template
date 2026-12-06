package com.example.tv.ui.details

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Surface
import androidx.tv.material3.Text
import com.example.tv.R
import com.example.tv.data.SampleCatalog
import com.example.tv.navigation.Route
import com.example.tv.ui.StatusMessage
import com.example.tv.ui.theme.AppTheme

@Composable
fun DetailsRoute(
    route: Route.Details,
    modifier: Modifier = Modifier,
    viewModel: DetailsViewModel =
        hiltViewModel<DetailsViewModel, DetailsViewModel.Factory>(
            creationCallback = { factory -> factory.create(route) },
        ),
) {
  val state by viewModel.uiState.collectAsStateWithLifecycle()
  DetailsScreen(state = state, modifier = modifier)
}

@Composable
fun DetailsScreen(state: DetailsUiState, modifier: Modifier = Modifier) {
  Surface(modifier = modifier.fillMaxSize()) {
    when (state) {
      DetailsUiState.Loading -> StatusMessage(stringResource(R.string.loading))
      DetailsUiState.NotFound -> StatusMessage(stringResource(R.string.item_not_found))
      is DetailsUiState.Success ->
          Text(
              text = state.item.title,
              style = MaterialTheme.typography.displaySmall,
              modifier = Modifier.padding(48.dp),
          )
    }
  }
}

@Preview(device = Devices.TV_1080p)
@Composable
internal fun DetailsScreenPreview() {
  AppTheme {
    DetailsScreen(
        state = DetailsUiState.Success(SampleCatalog.first()),
    )
  }
}
