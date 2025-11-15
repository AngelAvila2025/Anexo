package mx.edu.utez.anexo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import mx.edu.utez.anexo.data.local.PreferenceManager
import mx.edu.utez.anexo.data.repository.CarRepository
import mx.edu.utez.anexo.ui.screens.*
import mx.edu.utez.anexo.viewmodel.CarViewModel
import mx.edu.utez.anexo.viewmodel.CarViewModelFactory
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Surface as MSurface
import androidx.compose.material3.Button

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = PreferenceManager(applicationContext)
        val repo = CarRepository(prefs)
        val factory = CarViewModelFactory(repo)

        setContent {
            MaterialTheme {
                val navController = rememberNavController()
                // crear viewmodel con factory
                val carViewModel: CarViewModel = viewModel(factory = factory)

                NavHost(navController = navController, startDestination = "login") {
                    composable("login") {
                        LoginScreen(nav = navController)
                    }
                    composable("list") {
                        CarListScreen(vm = carViewModel, nav = navController)
                    }
                    composable("detail") {
                        CarDetailScreen(vm = carViewModel, nav = navController)
                    }
                    composable("add") {
                        AddEditCarScreen(vm = carViewModel, nav = navController)
                    }
                    composable("cart") {
                        CartScreen(vm = carViewModel, nav = navController)
                    }
                }
            }
        }
    }
}
