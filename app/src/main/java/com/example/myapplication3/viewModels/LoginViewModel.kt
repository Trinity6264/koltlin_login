package com.example.myapplication3.viewModels

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication3.ApiService
import com.example.myapplication3.models.LoginState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

class LoginViewModel(
   private val _apiService: ApiService
): ViewModel() {

    private var  _loginState: MutableState<LoginState> = mutableStateOf(LoginState.Idle);
    val loginState: State<LoginState> = _loginState;

         fun login(email: String, password: String): Unit {
            viewModelScope.launch {
                try {
                    _loginState.value = LoginState.Loading;
                    delay(5.seconds);
                    _apiService.login(email, password);
                    _loginState.value = LoginState.Success("Login successful");
                } catch (e: IllegalArgumentException) {
                    _loginState.value = LoginState.Error(e.message ?: "Unknown error");
                }
                catch (e: Exception) {
                    _loginState.value = LoginState.Error(e.message ?: "Unknown error");
                }
            }
        }
}