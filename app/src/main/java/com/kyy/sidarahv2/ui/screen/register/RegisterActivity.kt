package com.kyy.sidarahv2.ui.screen.register

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.kyy.sidarahv2.data.remote.RetrofitClient
import com.kyy.sidarahv2.data.repository.AuthRepository
import com.kyy.sidarahv2.ui.screen.login.LoginActivity
import com.kyy.sidarahv2.ui.screen.welcome.WelcomeActivity
import com.kyy.sidarahv2.ui.theme.SidarahTheme
import kotlinx.coroutines.launch

class RegisterActivity : ComponentActivity() {

    private val viewModel: RegisterViewModel by viewModels {
        object : androidx.lifecycle.ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                val repository = AuthRepository(RetrofitClient.apiService)
                return RegisterViewModel(repository) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Amati state dari ViewModel
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.registerState.collect { state ->
                    when (state) {
                        is RegisterState.Success -> {
                            Toast.makeText(this@RegisterActivity, "Registrasi berhasil!", Toast.LENGTH_SHORT).show()
                            // Arahkan ke WelcomeActivity setelah sukses
                            val intent = Intent(this@RegisterActivity, WelcomeActivity::class.java)
                            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                            startActivity(intent)
                            finish()
                        }
                        is RegisterState.Error -> {
                            Toast.makeText(this@RegisterActivity, state.message, Toast.LENGTH_SHORT).show()
                        }
                        else -> {
                            // Idle atau Loading: tidak perlu aksi
                        }
                    }
                }
            }
        }

        setContent {
            SidarahTheme {
                RegisterScreen(
                    onBackClick = { finish() },
                    onLoginClick = {
                        startActivity(Intent(this@RegisterActivity, LoginActivity::class.java))
                        finish()
                    },
                    onRegisterClick = { name, email, password, confirmPassword ->
                        // Kirim data ke ViewModel untuk panggil API
                        viewModel.register(name, email, password, confirmPassword)
                    }
                )
            }
        }
    }
}