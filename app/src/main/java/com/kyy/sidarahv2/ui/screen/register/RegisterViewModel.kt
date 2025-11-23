package com.kyy.sidarahv2.ui.screen.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kyy.sidarahv2.data.remote.model.RegisterRequest
import com.kyy.sidarahv2.data.remote.model.RegisterResponse
import com.kyy.sidarahv2.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class RegisterState {
    object Idle : RegisterState()
    object Loading : RegisterState()
    data class Success(val token: String, val userId: Int) : RegisterState()
    data class Error(val message: String) : RegisterState()
}

class RegisterViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _registerState = MutableStateFlow<RegisterState>(RegisterState.Idle)
    val registerState: StateFlow<RegisterState> = _registerState

    fun register(name: String, email: String, password: String, confirmPassword: String) {
        // Validasi di ViewModel
        if (name.isBlank()) {
            _registerState.value = RegisterState.Error("Nama lengkap wajib diisi")
            return
        }
        if (email.isBlank()) {
            _registerState.value = RegisterState.Error("Email wajib diisi")
            return
        }
        if (password.length < 6) {
            _registerState.value = RegisterState.Error("Password minimal 6 karakter")
            return
        }
        if (password != confirmPassword) {
            _registerState.value = RegisterState.Error("Password tidak cocok")
            return
        }

        viewModelScope.launch {
            _registerState.value = RegisterState.Loading
            try {
                val request = RegisterRequest(
                    name = name,
                    email = email,
                    password = password,
                    passwordConfirmation = confirmPassword
                )
                val response = authRepository.register(request)

                if (response.isSuccessful) {
                    val body = response.body()
                    if (body != null && body.status) {
                        _registerState.value = RegisterState.Success(body.token, body.user.id)
                    } else {
                        _registerState.value = RegisterState.Error(
                            body?.message ?: "Registrasi gagal: Response tidak valid"
                        )
                    }
                } else {
                    // Penanganan error HTTP lebih detail
                    val errorMessage = when (response.code()) {
                        422 -> {
                            // Ambil pesan error dari body jika ada
                            try {
                                val errorBody = response.errorBody()?.string()
                                "Data tidak valid: ${errorBody ?: "Email sudah terdaftar"}"
                            } catch (e: Exception) {
                                "Email sudah terdaftar atau data tidak valid"
                            }
                        }
                        400 -> "Permintaan tidak valid"
                        401 -> "Tidak diizinkan"
                        else -> "Terjadi kesalahan (${response.code()})"
                    }
                    _registerState.value = RegisterState.Error(errorMessage)
                }
            } catch (e: java.net.UnknownHostException) {
                _registerState.value = RegisterState.Error("Tidak ada koneksi internet")
            } catch (e: java.net.SocketTimeoutException) {
                _registerState.value = RegisterState.Error("Waktu koneksi habis")
            } catch (e: Exception) {
                _registerState.value = RegisterState.Error("Kesalahan: ${e.localizedMessage ?: "Coba lagi"}")
            }
        }
    }

    fun resetState() {
        _registerState.value = RegisterState.Idle
    }
}