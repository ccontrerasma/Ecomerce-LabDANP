package com.example.recompositionapp.data

import com.example.recompositionapp.model.Product

object ProductRepository {

    fun getProducts(): List<Product> {

        return listOf(
            Product(
                1,
                "Laptop",
                3500.0,
                "Laptop gamer Ryzen 7"
            ),
            Product(
                2,
                "Mouse",
                120.0,
                "Mouse Logitech inalámbrico"
            ),
            Product(
                3,
                "Teclado",
                180.0,
                "Teclado mecánico RGB"
            ),
            Product(
                4,
                "Monitor",
                900.0,
                "Monitor 24 pulgadas"
            ),
            Product(
                5,
                "Audífonos",
                250.0,
                "Audífonos Bluetooth"
            )
        )
    }
}