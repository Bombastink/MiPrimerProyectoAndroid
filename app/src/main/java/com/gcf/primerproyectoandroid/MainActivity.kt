package com.gcf.primerproyectoandroid

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.gcf.primerproyectoandroid.ui.MainScreen
import com.gcf.primerproyectoandroid.ui.MainUiState
import com.gcf.primerproyectoandroid.ui.theme.PrimerProyectoAndroidTheme

//Comentario
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PrimerProyectoAndroidTheme {
                MainScreen(
                    uiState = MainUiState(
                        welcomeMessage = getString(R.string.bienvenido)
                    ),
                    onEntrarClick = {
                        Toast.makeText(this, getString(R.string.entrar), Toast.LENGTH_SHORT).show()
                    }
                )
            }
        }
    }
}
