package com.example.profileview.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.profileview.model.ProfileViewModel
import com.example.profileview.ui.screens.components.ProfileDisplay
import com.example.profileview.ui.screens.components.ProfileTextField

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mon Profil") }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProfileDisplay(
                firstName = uiState.firstName,
                lastName = uiState.lastName,
                age = uiState.age,
                profession = uiState.profession
            )

            ProfileTextField(
                value = uiState.firstName,
                onValueChange = viewModel::updateFirstName,
                label = "Prénom"
            )
            ProfileTextField(
                value = uiState.lastName,
                onValueChange = viewModel::updateLastName,
                label = "Nom"
            )
            ProfileTextField(
                value = uiState.age,
                onValueChange = viewModel::updateAge,
                label = "Âge",
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number
                )
            )
            ProfileTextField(
                value = uiState.profession,
                onValueChange = viewModel::updateProfession,
                label = "Profession"
            )

            Button(
                onClick = viewModel::resetProfile,
                modifier = Modifier.padding(16.dp)
            ) {
                Text("Tout effacer")
            }
        }
    }
}