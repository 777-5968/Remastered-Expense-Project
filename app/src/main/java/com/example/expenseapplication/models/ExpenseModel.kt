package com.felix.expenseapplication.models

data class Expense(
    val id: Int,
    val title: String,
    val amount: Double,
    val category: String,
    val date: Long = System.currentTimeMillis()
)