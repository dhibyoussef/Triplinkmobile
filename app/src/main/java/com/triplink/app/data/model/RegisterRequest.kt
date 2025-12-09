package com.triplink.app.data.model

data class RegisterRequest(
    val email: String,
    val password: String,
    val firstName: String,
    val lastName: String,
    val phone: String,
    val travelStyles: List<String> = emptyList(),
    val interests: List<String> = emptyList()
)