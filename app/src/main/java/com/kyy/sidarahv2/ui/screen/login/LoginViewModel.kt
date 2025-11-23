package com.kyy.sidarahv2.ui.screen.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kyy.sidarahv2.data.remote.model.LoginResponse
import com.kyy.sidarahv2.data.repository.AuthRepository //
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

// State untuk login
sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    data class Success(val data: LoginResponse) : LoginState()
    data class Error(val message: String) : LoginState()
}

class LoginViewModel(
    private val repository: AuthRepository
) : ViewModel() {

    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _loginState.value = LoginState.Error("Email atau password tidak boleh kosong")
            return
        }

        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            try {
                val response = repository.login(email, password)
                if (response.isSuccessful) {
                    val body = response.body()
                    if (body != null) {
                        if (body.status) {
                            _loginState.value = LoginState.Success(body)
                        } else {
                            _loginState.value = LoginState.Error(body.message)
                        }
                    } else {
                        _loginState.value = LoginState.Error("Login gagal: Response kosong")
                    }
                } else {
                    // Tangani error non-200 (401, 500, dll)
                    val errorMsg = when (response.code()) {
                        401 -> "Email atau password salah"
                        422 -> "Data tidak valid"
                        else -> "Terjadi kesalahan (${response.code()})"
                    }
                    _loginState.value = LoginState.Error(errorMsg)
                }
            } catch (e: java.net.UnknownHostException) {
                _loginState.value = LoginState.Error("Tidak ada koneksi internet")
            } catch (e: Exception) {
                _loginState.value = LoginState.Error("Terjadi kesalahan: ${e.localizedMessage ?: "Coba lagi"}")
            }
        }
    }

    fun resetState() {
        _loginState.value = LoginState.Idle
    }
}