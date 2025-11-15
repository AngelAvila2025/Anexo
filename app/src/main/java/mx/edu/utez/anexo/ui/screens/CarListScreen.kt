package mx.edu.utez.anexo.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import mx.edu.utez.anexo.data.model.Carro
import mx.edu.utez.anexo.viewmodel.CarViewModel
import androidx.compose.ui.res.painterResource

@Composable
fun CarListScreen(vm: CarViewModel, nav: NavController) {
    val cars = vm.cars
    Column(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        Box(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
            Text("Carrazos - Autos", color = Color.White)
        }
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        ) {
            items(cars) { car ->
                CarItem(car, onClick = {
                    vm.selectCar(car.id)
                    nav.navigate("detail")
                }, onLongClick = {
                    vm.deleteCar(car.id)
                }, onAddCart = {
                    vm.addToCart(car)
                })
            }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            androidx.compose.material3.Button(onClick = { nav.navigate("add") }) {
                Text("Agregar auto")
            }
            androidx.compose.material3.Button(onClick = { nav.navigate("cart") }) {
                Text("Ver carrito (${vm.cartItems.size})")
            }
        }
    }
}

@Composable
fun CarItem(car: Carro, onClick: ()->Unit, onLongClick: ()->Unit, onAddCart: ()->Unit) {
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(8.dp)
        .clickable { onClick() }
    ) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = car.imagen),
                contentDescription = car.nombre,
                modifier = Modifier.size(80.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text(car.nombre)
                Text(car.descripcion)
                Spacer(Modifier.height(6.dp))
                Row {
                    Text("$${car.precio}")
                    Spacer(Modifier.width(12.dp))
                    androidx.compose.material3.Button(onClick = onAddCart) {
                        Text("Agregar")
                    }
                }
            }
        }
    }
}
