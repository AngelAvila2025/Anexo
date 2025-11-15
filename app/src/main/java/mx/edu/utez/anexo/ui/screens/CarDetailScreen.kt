package mx.edu.utez.anexo.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import mx.edu.utez.anexo.viewmodel.CarViewModel
import androidx.compose.ui.res.painterResource

@Composable
fun CarDetailScreen(vm: CarViewModel, nav: NavController) {
    val id = vm.selectedCarId
    val car = vm.cars.firstOrNull { it.id == id } ?: return
    Column(modifier = Modifier.fillMaxSize().background(Color.Black).padding(16.dp)) {
        Image(painter = painterResource(car.imagen), contentDescription = car.nombre, modifier = Modifier.fillMaxWidth().height(220.dp))
        Spacer(Modifier.height(12.dp))
        Text(car.nombre, color = Color.White)
        Spacer(Modifier.height(6.dp))
        Text(car.descripcion, color = Color.LightGray)
        Spacer(Modifier.height(12.dp))
        Text("$${car.precio}", color = Color.White)
        Spacer(Modifier.height(12.dp))
        androidx.compose.material3.Button(onClick = {
            vm.addToCart(car)
            nav.navigate("list") {
                popUpTo("list")
            }
        }) {
            Text("Agregar al carrito")
        }
    }
}
