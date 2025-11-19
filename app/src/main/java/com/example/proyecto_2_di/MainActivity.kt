package com.example.proyecto_2_di

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.proyecto_2_di.componentes.myFuncionEjecutadora
import com.example.proyecto_2_di.componentes.myPantallaEjercico2

import com.example.proyecto_2_di.ui.theme.PROYECTO_2_DITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PROYECTO_2_DITheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        // EJRICICO 1
        //myFuncionEjecutadora()

        // EJERCICIO 2
        myPantallaEjercico2()

    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PROYECTO_2_DITheme {
        Greeting("Android")
    }
}



