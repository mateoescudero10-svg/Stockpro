package com.example.myapplication

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class StockViewModel : ViewModel() {
    private val _productos = mutableStateListOf(
        Producto(1, "Clavos 2\"", "Paquete de 100 unidades", 5.50, 10),
        Producto(2, "Martillo Galponero", "Mango de madera de alta resistencia", 12.00, 3),
        Producto(3, "Cinta Métrica 5m", "Cinta metálica con bloqueo", 8.25, 15),
        Producto(4, "Destornillador Phillips", "Punta imantada, mango ergonómico", 4.50, 2),
        Producto(5, "Taladro Inalámbrico", "Batería de 18V, incluye cargador", 85.00, 7),
        Producto(6, "Nivel de Mano", "3 burbujas, estructura de aluminio", 15.75, 4)
    )

    val productos: List<Producto> get() = _productos

    fun obtenerProducto(id: Int): Producto? {
        return _productos.find { it.id == id }
    }

    fun actualizarStock(id: Int, nuevaCantidad: Int) {
        val index = _productos.indexOfFirst { it.id == id }
        if (index != -1 && nuevaCantidad >= 0) {
            _productos[index] = _productos[index].copy(stockActual = nuevaCantidad)
        }
    }

    fun calcularValorTotalInventario(): Double {
        return _productos.sumOf { it.precio * it.stockActual }
    }

    fun obtenerProductosEnRiesgo(): Int {
        return _productos.count { it.stockActual == 0 }
    }

    fun filtrarStockCritico(): List<Producto> {
        return _productos.filter { it.stockActual < 5 }
    }
}
