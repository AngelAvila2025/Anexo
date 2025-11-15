package mx.edu.utez.anexo.data.repository

import android.util.Log
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import mx.edu.utez.anexo.data.local.PreferenceManager
import mx.edu.utez.anexo.data.model.Carro

class CarRepository(private val prefs: PreferenceManager) {
    private val gson = Gson()
    private val TAG = "CarRepository"
    private val listType = object : TypeToken<List<Carro>>() {}.type

    fun loadCars(): List<Carro> {
        return try {
            val json = prefs.getCarsJson()
            if (json.isBlank()) emptyList() else gson.fromJson(json, listType) ?: emptyList()
        } catch (e: Exception) {
            Log.e(TAG, "Error loading cars: ${e.message}", e)
            emptyList()
        }
    }

    fun saveCars(cars: List<Carro>) {
        try {
            val json = gson.toJson(cars)
            prefs.saveCarsJson(json)
        } catch (e: Exception) {
            Log.e(TAG, "Error saving cars: ${e.message}", e)
        }
    }
}
