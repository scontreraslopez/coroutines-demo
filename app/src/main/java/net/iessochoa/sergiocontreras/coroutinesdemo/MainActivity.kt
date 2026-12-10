package net.iessochoa.sergiocontreras.coroutinesdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import net.iessochoa.sergiocontreras.coroutinesdemo.ui.screens.PrimeRoute
import net.iessochoa.sergiocontreras.coroutinesdemo.ui.theme.CoroutinesDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CoroutinesDemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PrimeRoute(Modifier.padding(innerPadding))
                }
            }
        }
    }
}
