package com.example.roomdbjetpack.ui.uidesign

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.roomdbjetpack.repoview.UserViewModel
import com.example.roomdbjetpack.room.UserProfile


@Composable
fun UserListScreen(viewModel: UserViewModel, onAddClick: () -> Unit, onEdit: (UserProfile) -> Unit) {
    val users by viewModel.users.observeAsState(emptyList())

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(users) { user ->
                UserItem(
                    user = user,
                    onDelete = { viewModel.delete(user) },
                    onEdit = { onEdit(user) }
                )
            }
        }
    }
}

@Composable
fun UserItem(user: UserProfile, onDelete: () -> Unit, onEdit: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(user.name, style = MaterialTheme.typography.titleLarge)
            Text(user.email)
            Text("DOB: ${user.dob}")
            Text("District: ${user.district}")
            Text("Mobile: ${user.mobile}")

            Row {
                Button(
                    modifier = Modifier.padding(4.dp),
                    onClick = onEdit
                ) { Text("Edit") }

                Button(
                    modifier = Modifier.padding(4.dp),
                    onClick = onDelete,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                ) { Text("Delete") }
            }
        }
    }
}
