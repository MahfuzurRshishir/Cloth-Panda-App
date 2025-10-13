package com.mobileappdevelopment.clothpanda.viewmodel

import androidx.lifecycle.*
import com.mobileappdevelopment.clothpanda.data.repository.AuthRepository
import kotlinx.coroutines.launch

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class Success(val message: String) : AuthState()
    data class Error(val error: String) : AuthState()
}

class AuthViewModel(private val repo: AuthRepository = AuthRepository()) : ViewModel() {

    private val _state = MutableLiveData<AuthState>(AuthState.Idle)
    val state: LiveData<AuthState> = _state

    fun signUp(email: String, password: String, name: String) {
        _state.value = AuthState.Loading
        viewModelScope.launch {
            val result = repo.signUp(email, password, name)
            _state.value = result.fold(
                onSuccess = { AuthState.Success("Signup successful. Check your email for verification.") },
                onFailure = { AuthState.Error(it.localizedMessage ?: "Signup failed") }
            )
        }
    }

    fun signIn(email: String, password: String) {
        _state.value = AuthState.Loading
        viewModelScope.launch {
            val result = repo.signIn(email, password)
            _state.value = result.fold(
                onSuccess = { AuthState.Success("Login successful!") },
                onFailure = { AuthState.Error(it.localizedMessage ?: "Login failed") }
            )
        }
    }

    fun resetPassword(email: String) {
        _state.value = AuthState.Loading
        viewModelScope.launch {
            val result = repo.resetPassword(email)
            _state.value = result.fold(
                onSuccess = { AuthState.Success("Password reset email sent.") },
                onFailure = { AuthState.Error(it.localizedMessage ?: "Reset failed") }
            )
        }
    }
}
