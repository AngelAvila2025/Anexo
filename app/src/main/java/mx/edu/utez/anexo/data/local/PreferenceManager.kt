package mx.edu.utez.anexo.data.local

import android.content.Context
import android.content.SharedPreferences

class PreferenceManager(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("carrazos_prefs", Context.MODE_PRIVATE)

    private val KEY_CARS_JSON = "key_cars_json"

    fun getCarsJson(): String {
        return prefs.getString(KEY_CARS_JSON, "") ?: ""
    }

    fun saveCarsJson(json: String) {
        prefs.edit().putString(KEY_CARS_JSON, json).apply()
    }
}
