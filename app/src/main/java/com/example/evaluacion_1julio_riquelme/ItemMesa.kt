package com.example.evaluacion_1julio_riquelme

class ItemMesa(
    var cantidad: Int,
    val itemMenu: ItemMenu
) {
    fun calcularSubtotal(): Int {
        return itemMenu.obtenerPrecioNumerico() * cantidad
    }
}