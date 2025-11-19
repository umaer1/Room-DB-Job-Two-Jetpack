package com.example.roomdbjetpack.repoview

import com.example.roomdbjetpack.room.UserProfile
import com.example.roomdbjetpack.room.UserProfileDao

class UserRepository(private val dao: UserProfileDao) {
    val allUsers = dao.getAllUserProfiles()

    suspend fun insert(user: UserProfile) = dao.insert(user)
    suspend fun update(user: UserProfile) = dao.update(user)
    suspend fun delete(user: UserProfile) = dao.delete(user)
}