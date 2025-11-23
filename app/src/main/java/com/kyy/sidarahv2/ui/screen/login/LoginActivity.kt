package com.kyy.sidarahv2.ui.screen.login

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.kyy.sidarahv2.data.repository.AuthRepository
import com.kyy.sidarahv2.data.remote.RetrofitClient
import com.kyy.sidarahv2.ui.screen.mainapp.MainAppActivity
import com.kyy.sidarahv2.ui.screen.register.RegisterActivity
import com.kyy.sidarahv2.ui.theme.SidarahTheme
import kotlinx.coroutines.launch

class LoginActivity : ComponentActivity() {

    private val viewModel: LoginViewModel by viewModels {
        object : androidx.lifecycle.ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                val repository = AuthRepository(RetrofitClient.apiService)
                return LoginViewModel(repository) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔁 Amati StateFlow dengan benar
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.loginState.collect { state ->
                    when (state) {
                        is LoginState.Success -> {
                            startActivity(Intent(this@LoginActivity, MainAppActivity::class.java))
                            finish()
                        }
                        is LoginState.Error -> {
                            Toast.makeText(this@LoginActivity, state.message, Toast.LENGTH_SHORT).show()
                        }
                        else -> {}
                    }
                }
            }
        }

        setContent {
            SidarahTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    LoginScreen(
                        onBackClick = { onBackPressed() },
                        onLoginClick = { email: String, password: String ->
                            // 🔔 Toast saat tombol diklik
                            Toast.makeText(this@LoginActivity, "Mencoba login...", Toast.LENGTH_SHORT).show()

                            viewModel.login(email, password)
                        },
                        onRegisterClick = { startActivity(Intent(this, RegisterActivity::class.java))
                            finish()},
                        onForgotPasswordClick = { /* TODO */ }
                    )
                }
            }
        }
    }
}