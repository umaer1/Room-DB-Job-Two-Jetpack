package com.example.roomdbjetpack.repoview

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.roomdbjetpack.room.UserDatabase
import com.example.roomdbjetpack.room.UserProfile
import kotlinx.coroutines.launch

class UserViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = UserDatabase.Companion.getDatabase(application).userProfileDao()
    private val repository = UserRepository(dao)

    val users: LiveData<List<UserProfile>> = repository.allUsers

    fun insert(user: UserProfile) = viewModelScope.launch { repository.insert(user) }
    fun update(user: UserProfile) = viewModelScope.launch { repository.update(user) }
    fun delete(user: UserProfile) = viewModelScope.launch { repository.delete(user) }
}