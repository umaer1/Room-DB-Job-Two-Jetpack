package com.example.roomdbjetpack.ui.uidesign

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.roomdbjetpack.repoview.UserViewModel
import com.example.roomdbjetpack.room.UserProfile

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditScreen(
    viewModel: UserViewModel,
    existing: UserProfile? = null,
    onSave: () -> Unit
) {
    var name by remember { mutableStateOf(existing?.name ?: "") }
    var email by remember { mutableStateOf(existing?.email ?: "") }
    var dob by remember { mutableStateOf(existing?.dob ?: "") }
    var district by remember { mutableStateOf(existing?.district ?: "") }
    var mobile by remember { mutableStateOf(existing?.mobile ?: "") }

    Scaffold(
        topBar = { TopAppBar(title = { Text(if (existing == null) "Add User" else "Edit User") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                val user = UserProfile(
                    id = existing?.id ?: 0,
                    name = name,
                    email = email,
                    dob = dob,
                    district = district,
                    mobile = mobile
                )

                if (existing == null) viewModel.insert(user)
                else viewModel.update(user)

                onSave()
            }) {
                Icon(Icons.Default.Check, contentDescription = "Save")
            }
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
            OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") })
            OutlinedTextField(value = dob, onValueChange = { dob = it }, label = { Text("DOB") })
            OutlinedTextField(value = district, onValueChange = { district = it }, label = { Text("District") })
            OutlinedTextField(value = mobile, onValueChange = { mobile = it }, label = { Text("Mobile") })
        }
    }
}

