package com.triplink.app.data.model

import com.google.gson.annotations.SerializedName

data class AdminStats(
    @SerializedName("totalUsers")
    val totalUsers: Int = 0,

    @SerializedName("activeUsers")
    val activeUsers: Int = 0,

    @SerializedName("suspendedUsers")
    val suspendedUsers: Int = 0,

    @SerializedName("pendingUsers")
    val pendingUsers: Int = 0,

    @SerializedName("totalDestinations")
    val totalDestinations: Int = 0,

    @SerializedName("totalBookings")
    val totalBookings: Int = 0,

    @SerializedName("totalRevenue")
    val totalRevenue: Double = 0.0,

    @SerializedName("recentUsers")
    val recentUsers: List<User> = emptyList(),

    @SerializedName("recentDestinations")
    val recentDestinations: List<Destination> = emptyList()
)

data class UserAction(
    val userId: Int,
    val action: String,
    val timestamp: String
)
