package com.example.evaluacion_1julio_riquelme

class ItemMenu(
    val nombre: String,
    val precio: String
) {
    fun obtenerPrecioNumerico(): Int {
        return precio
            .replace(".", "")
            .replace("$", "")
            .trim()
            .toIntOrNull() ?: 0
    }
}