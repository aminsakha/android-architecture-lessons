package com.example.myapplication

data class UsersResponse(
    val results: List<User> = emptyList()
)

data class User(
    val name: UserName = UserName(),
    val email: String = "",
    val picture: UserPicture = UserPicture()
) {
    val fullName: String
        get() = "${name.first} ${name.last}".trim()
}

data class UserName(
    val first: String = "",
    val last: String = ""
)

data class UserPicture(
    val large: String = "",
    val medium: String = "",
    val thumbnail: String = ""
)

