package mx.edu.utez.anexo.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import mx.edu.utez.anexo.viewmodel.CarViewModel

@Composable
fun CartScreen(vm: CarViewModel, nav: NavController) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Carrito - ${vm.cartItems.size} items")
        Spacer(Modifier.height(8.dp))
        vm.cartItems.forEach { c ->
            Text("${c.nombre} - $${c.precio}")
            Spacer(Modifier.height(6.dp))
        }
        Spacer(Modifier.height(12.dp))
        androidx.compose.material3.Button(onClick = {
            vm.clearCart()
            nav.navigate("list") {
                popUpTo("list") { inclusive = false }
            }
        }) {
            Text("Pagar / Limpiar carrito")
        }
    }
}
