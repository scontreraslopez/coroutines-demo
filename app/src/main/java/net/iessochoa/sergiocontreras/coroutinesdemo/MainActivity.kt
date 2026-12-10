package net.iessochoa.sergiocontreras.coroutinesdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import net.iessochoa.sergiocontreras.coroutinesdemo.ui.theme.CoroutinesDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CoroutinesDemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PrimeScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun PrimeScreen(modifier: Modifier = Modifier) {
    val state = remember { PrimeDemoState() }

    Column(modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // OJO: esto se ejecuta en el hilo principal y lo bloquea hasta terminar.
        Button(onClick = { state.runSequential() }) {
            Text("Buscar primos ($START_NUMBER..$END_NUMBER)")
        }

        Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            TileColumn("Primos encontrados", Modifier.weight(1f)) {
                items(state.primeColumn.toList()) { Tile(it.toString()) }
            }
            TileColumn("Raíces calculadas", Modifier.weight(1f)) {
                items(state.sqrtColumn.toList()) { Tile(it.label) }
            }
        }
    }
}

@Composable
private fun TileColumn(
    title: String,
    modifier: Modifier = Modifier,
    content: androidx.compose.foundation.lazy.LazyListScope.() -> Unit,
) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(title, style = MaterialTheme.typography.titleMedium)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp), content = content)
    }
}

@Composable
private fun Tile(text: String) {
    Card(
        Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
    ) {
        Text(text, Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
    }
}
