package mx.edu.utez.anexo.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import mx.edu.utez.anexo.data.model.Carro
import mx.edu.utez.anexo.viewmodel.CarViewModel
import mx.edu.utez.anexo.ui.components.SimpleTextField

@Composable
fun AddEditCarScreen(vm: CarViewModel, nav: NavController) {
    var nombre by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var precioText by remember { mutableStateOf("") }
    // para este ejemplo asignamos la imagen civic por defecto
    val imagenRes = mx.edu.utez.anexo.R.drawable.civic

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Agregar / Editar auto")
        Spacer(Modifier.height(8.dp))
        SimpleTextField("Nombre", nombre) { nombre = it }
        Spacer(Modifier.height(8.dp))
        SimpleTextField("Descripcion", descripcion) { descripcion = it }
        Spacer(Modifier.height(8.dp))
        SimpleTextField("Precio", precioText) { precioText = it }

        Spacer(Modifier.height(12.dp))
        androidx.compose.material3.Button(onClick = {
            val precio = precioText.toDoubleOrNull() ?: 0.0
            val newCar = Carro(vm.nextId(), nombre, descripcion, precio, imagenRes)
            vm.addCar(newCar)
            nav.navigate("list") {
                popUpTo("list") { inclusive = false }
            }
        }) {
            Text("Guardar")
        }
    }
}
