package com.example.myapplication

class UsersRepository(private val api: UsersApi = RetrofitProvider.usersApi) {
    suspend fun loadUsers(): List<User> {
        return api.getUsers(results = 10).results
    }
}

