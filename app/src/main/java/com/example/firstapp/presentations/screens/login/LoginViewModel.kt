package com.example.firstapp.presentations.screens.login

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstapp.data.local.entity.UserEntity
import com.example.firstapp.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _user = MutableStateFlow<UserEntity?>(null)
    val user: StateFlow<UserEntity?> = _user
    fun loadUserFlow(email : String){
        viewModelScope.launch {
            _user.value = userRepository.getUserByEmail(email)
        }
    }

    var userState by mutableStateOf<UserEntity?>(null)
        private set
    fun loadUser(email: String){
        viewModelScope.launch {
            userRepository.getUserByEmail(email)
        }
    }
    fun saveUser(email: String, password: String){
        viewModelScope.launch {
            userRepository.insertUser(UserEntity(
                email = email,
                password = password
            ))
            userState = userEntity
        }
    }
}