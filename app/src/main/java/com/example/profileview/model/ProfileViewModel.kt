package com.example.profileview.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class ProfileViewModel : ViewModel() {

        private val _uiState = MutableStateFlow(ProfileState())
        val uiState: StateFlow<ProfileState> = _uiState.asStateFlow()

        fun updateFirstName(value: String) {
            _uiState.value = _uiState.value.copy(firstName = value)
        }

        fun updateLastName(value: String) {
            _uiState.value = _uiState.value.copy(lastName = value)
        }

        fun updateAge(value: String) {
            _uiState.value = _uiState.value.copy(age = value)
        }

        fun updateProfession(value: String) {
            _uiState.value = _uiState.value.copy(profession = value)
        }

        fun resetProfile() {
            viewModelScope.launch {
                _uiState.value = ProfileState()
            }
        }
    }
