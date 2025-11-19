package com.example.roomdbjetpack
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.roomdbjetpack.repoview.UserViewModel
import com.example.roomdbjetpack.room.UserProfile
import com.example.roomdbjetpack.ui.uidesign.AddEditScreen
import com.example.roomdbjetpack.ui.uidesign.UserListScreen


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel: UserViewModel = viewModel()

            var screen by remember { mutableStateOf("list") }
            var selectedUser by remember { mutableStateOf<UserProfile?>(null) }

            when (screen) {
                "list" -> UserListScreen(
                    viewModel,
                    onAddClick = { screen = "add" },
                    onEdit = {
                        selectedUser = it
                        screen = "edit"
                    }
                )
                "add" -> AddEditScreen(
                    viewModel,
                    existing = null,
                    onSave = { screen = "list" }
                )
                "edit" -> AddEditScreen(
                    viewModel,
                    existing = selectedUser,
                    onSave = { screen = "list" }
                )
            }
        }
    }
}
