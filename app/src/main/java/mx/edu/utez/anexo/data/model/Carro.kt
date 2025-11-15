package mx.edu.utez.anexo.data.model

data class Carro(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val precio: Double,
    val imagen: Int // resource id
)
