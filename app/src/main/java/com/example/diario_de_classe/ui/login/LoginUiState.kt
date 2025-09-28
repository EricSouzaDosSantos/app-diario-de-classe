package com.example.diario_de_classe.ui.login

data class LoginUiState (
    val login: String = "",
    val password: String = "",
    val errorEmailOrPassword: Boolean = false,
    val labelLogin: String? = "",
    val labelPassword: String? = "",
    val loginSucess: Boolean = false
)