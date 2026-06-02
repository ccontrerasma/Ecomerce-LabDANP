package com.example.recompositionapp.data

object AuthRepository {

    fun login(
        email: String,
        password: String
    ): Boolean {

        val user = UserRepository.getUser()

        return user?.correo == email &&
                user.password == password
    }
}