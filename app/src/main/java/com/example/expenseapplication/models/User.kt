package com.felix.expenseapplication.models

data class User(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val currency: String = "USD",
    val darkMode: Boolean = false
)


