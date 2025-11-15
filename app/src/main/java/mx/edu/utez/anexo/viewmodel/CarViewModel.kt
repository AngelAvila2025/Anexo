package mx.edu.utez.anexo.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import mx.edu.utez.anexo.data.model.Carro
import mx.edu.utez.anexo.data.repository.CarRepository

class CarViewModel(private val repo: CarRepository) : ViewModel() {

    val cars = mutableStateListOf<Carro>()
    var selectedCarId by mutableStateOf<Int?>(null)
    val cartItems = mutableStateListOf<Carro>()

    init {
        loadFromRepo()
    }

    private fun loadFromRepo() {
        viewModelScope.launch(Dispatchers.IO) {
            val list = repo.loadCars()
            // pasar a hilo UI
            cars.clear()
            cars.addAll(list)
            // si la lista está vacía, inicializamos con ejemplo
            if (cars.isEmpty()) {
                val sample = sampleCars()
                cars.addAll(sample)
                repo.saveCars(cars.toList())
            }
        }
    }

    private fun persist() {
        viewModelScope.launch(Dispatchers.IO) {
            repo.saveCars(cars.toList())
        }
    }

    fun addCar(c: Carro) {
        if (cars.none { it.id == c.id }) {
            cars.add(c)
            persist()
        }
    }

    fun updateCar(updated: Carro) {
        val idx = cars.indexOfFirst { it.id == updated.id }
        if (idx >= 0) {
            cars[idx] = updated
            persist()
        }
    }

    fun deleteCar(id: Int) {
        cars.removeAll { it.id == id }
        cartItems.removeAll { it.id == id }
        persist()
    }

    fun selectCar(id: Int?) {
        selectedCarId = id
    }

    fun addToCart(c: Carro) {
        if (cartItems.none { it.id == c.id }) cartItems.add(c)
    }

    fun removeFromCart(c: Carro) {
        cartItems.removeAll { it.id == c.id }
    }

    fun clearCart() {
        cartItems.clear()
    }

    fun nextId(): Int = (cars.maxOfOrNull { it.id } ?: 0) + 1

    private fun sampleCars(): List<Carro> {
        // usa R.drawable.civic — asegúrate de crear ese drawable
        return listOf(
            Carro(1, "Honda Civic LX", "Compacto, eficiente y cómodo.", 250000.0, mx.edu.utez.anexo.R.drawable.civic),
            Carro(2, "Honda Civic Sport", "Versión deportiva con buen equipamiento.", 320000.0, mx.edu.utez.anexo.R.drawable.civic),
            Carro(3, "Honda Civic Touring", "Máximo confort y tecnología.", 420000.0, mx.edu.utez.anexo.R.drawable.civic)
        )
    }
}
