package com.triplink.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "users")
data class User(
    @PrimaryKey
    @SerializedName("id")
    val id: Int,

    @SerializedName("email")
    val email: String,

    @SerializedName("firstName")
    val firstName: String? = null,

    @SerializedName("lastName")
    val lastName: String? = null,

    @SerializedName("phone")
    val phone: String? = null,

    @SerializedName("profileImage")
    val profileImage: String? = null,

    @SerializedName("isVerified")
    val isVerified: Boolean = false,

    @SerializedName("isAdmin")
    val isAdmin: Boolean = false,

    @SerializedName("travelStyles")
    val travelStyles: List<String> = emptyList(),

    @SerializedName("interests")
    val interests: List<String> = emptyList(),

    @SerializedName("createdAt")
    val createdAt: String? = null,

    @SerializedName("updatedAt")
    val updatedAt: String? = null,

    @SerializedName("lastLogin")
    val lastLogin: String? = null
)