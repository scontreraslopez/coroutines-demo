package net.iessochoa.sergiocontreras.coroutinesdemo.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import net.iessochoa.sergiocontreras.coroutinesdemo.domain.model.SqrtResult
import net.iessochoa.sergiocontreras.coroutinesdemo.ui.components.TileCard
import net.iessochoa.sergiocontreras.coroutinesdemo.ui.components.TileColumn
import net.iessochoa.sergiocontreras.coroutinesdemo.ui.theme.CoroutinesDemoTheme

/** Versión "con estado": conecta el ViewModel con la pantalla. */
@Composable
fun PrimeRoute(
    modifier: Modifier = Modifier,
    viewModel: PrimeViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    PrimeScreen(
        uiState = uiState,
        onStartClick = viewModel::onStartClick,
        modifier = modifier,
    )
}

/** Versión "sin estado": solo pinta lo que le dan y avisa de los eventos. Previsualizable. */
@Composable
fun PrimeScreen(
    uiState: PrimeUiState,
    onStartClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Button(onClick = onStartClick, enabled = !uiState.isRunning) {
            Text("Buscar primos (${uiState.range.first}..${uiState.range.last})")
        }

        Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            TileColumn("Primos encontrados", Modifier.weight(1f)) {
                items(uiState.primes, key = { it }) { TileCard(it.toString()) }
            }
            TileColumn("Raíces calculadas", Modifier.weight(1f)) {
                items(uiState.sqrts, key = { it.prime }) { TileCard(it.label()) }
            }
        }
    }
}

private fun SqrtResult.label() = "sqrt($prime) = ${"%.2f".format(sqrt)}"

@Preview(showBackground = true)
@Composable
private fun PrimeScreenPreview() {
    CoroutinesDemoTheme {
        PrimeScreen(
            uiState = PrimeUiState(
                primes = listOf(7, 11, 13),
                sqrts = listOf(SqrtResult(2, 1.414), SqrtResult(3, 1.732), SqrtResult(5, 2.236)),
            ),
            onStartClick = {},
        )
    }
}
