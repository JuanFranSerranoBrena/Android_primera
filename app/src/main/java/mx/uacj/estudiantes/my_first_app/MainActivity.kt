package mx.uacj.estudiantes.my_first_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import mx.uacj.estudiantes.my_first_app.ui.theme.My_first_appTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            My_first_appTheme {
                Saludar("Frank")

            }
        }
        }
    }

@Composable
fun DistribucionColumna(texto: String) {
    Column {
        Text(text = "Esto es otro texto con ${texto}")
        Text(text = "Esto es otro texto con ${texto}")
        Text(text = "Esto es otro texto con ${texto}")
    }
}
@Composable
fun DistribucionFila(texto: String) {
    Row {
        Text(text = "Esto es otro texto con ${texto}")
        Text(text = "Esto es otro texto con ${texto}")
        Text(text = "Esto es otro texto con ${texto}")
    }
}

@Composable
fun Saludar(nombre: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello ${nombre}!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    My_first_appTheme {
        Saludar("Frank")
        DistribucionFila("Frank")
        DistribucionColumna("Franky")
    }
}
