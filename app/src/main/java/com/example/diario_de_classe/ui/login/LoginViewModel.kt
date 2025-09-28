package com.example.diario_de_classe.ui.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LoginViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    var login by mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    private var useWords: MutableSet<String> = mutableSetOf()
    private lateinit var currentWord: String

    init {
    }

    fun resetLogin() {
        useWords.clear()
        reset()
    }

    fun updateLogin(login: String) {
        this.login = login
        _uiState.value = _uiState.value.copy(login = login)
    reset()
    }

    fun updatePassword(password: String) {
        this.password = password
        _uiState.value = _uiState.value.copy(password = password)
    reset()
    }

    fun login() {
        val isValid = validateLogin(login, password)
        if (isValid) {
            _uiState.update { currentState ->
                currentState.copy(loginSucess = true)
            }
        } else {
            _uiState.update { currentState ->
                currentState.copy(
                    errorEmailOrPassword = true,
                    labelLogin = "Usuário ou senha inválidos",
                    labelPassword = "Usuário ou senha inválidos",
                    loginSucess = false
                )
            }
        }
    }

fun reset(){
        _uiState.update {
            currentState -> currentState.copy(
                login = "",
                password = "",
                errorEmailOrPassword = false,
                labelLogin = "",
                labelPassword = "",
                loginSucess = false
            )
        }
}

    fun validateLogin(login: String, password: String): Boolean {
        return login == "user" && password == "password"
    }

}