package com.example.evaluacion_1julio_riquelme

import kotlin.math.roundToInt

class CuentaMesa (
    val mesa: Int
){
    private val _items: MutableList<ItemMesa> = mutableListOf()
    val items: List<ItemMesa> get() = _items

    var aceptaPropina: Boolean = true

    fun agregarItem(itemMenu: ItemMenu, cantidad: Int){
        val nuevoItem = ItemMesa(itemMenu = itemMenu, cantidad = cantidad)
        _items.add(nuevoItem)
    }

    fun agregarItem(itemMesa: ItemMesa ){
        _items.add(itemMesa)
    }

    fun calcularTotalSinPropina(): Int {
        return _items.sumOf { it.calcularSubtotal() }
    }

    fun calcularPropina(): Int {
        if (!aceptaPropina) return 0
        return (calcularTotalSinPropina() * 0.10).roundToInt()
    }

    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
}