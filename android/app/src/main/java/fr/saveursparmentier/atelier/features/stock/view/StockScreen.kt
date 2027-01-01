package fr.saveursparmentier.atelier.features.stock.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import fr.saveursparmentier.atelier.R
import fr.saveursparmentier.atelier.features.stock.model.SensorStatus
import fr.saveursparmentier.atelier.features.stock.model.Stock
import fr.saveursparmentier.atelier.features.stock.model.StockUnit
import fr.saveursparmentier.atelier.features.stock.viewmodel.StockViewModel

@Composable
fun StockScreen(
    modifier: Modifier = Modifier,
    viewModel: StockViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    when {
        state.isLoading -> CircularProgressIndicator(modifier)
        state.hasError -> {
            Text(stringResource(R.string.stock_error))
        }
        else -> LazyColumn(modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {
            items(state.stocks) { stock -> StockRow(stock) }

        }
    }
}

@Composable
private fun StockRow(stock: Stock) {
    val unit = stringResource(
        when (stock.unit) {
            StockUnit.Kg -> R.string.unit_kg
            StockUnit.Litre -> R.string.unit_litre
            StockUnit.Piece -> R.string.unit_piece
        },
    )
    // mergeDescendants : TalkBack lit l'article d'un seul bloc
    Column(Modifier.semantics(mergeDescendants = true) {}) {
        Text(stock.name, style = MaterialTheme.typography.titleMedium)
        Text("${stock.quantity} $unit")
        if (stock.isBelowThreshold) {
            Text(stringResource(R.string.stock_below))
        }
        if (stock.sensorStatus == SensorStatus.Silent) {
            Text(stringResource(R.string.stock_silent))
        }
    }
}