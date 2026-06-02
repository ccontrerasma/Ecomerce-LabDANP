package com.example.recompositionapp.data

import com.example.recompositionapp.model.User

object RegisterRepository {

    fun register(
        nombre: String,
        correo: String,
        password: String
    ): Boolean {

        val user = User(
            nombre = nombre,
            correo = correo,
            password = password
        )

        UserRepository.saveUser(user)

        return true
    }
}