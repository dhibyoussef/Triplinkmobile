package com.triplink.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "destinations")
data class Destination(
    @PrimaryKey
    @SerializedName("id")
    val id: Int,

    @SerializedName("name")
    val name: String,

    @SerializedName("country")
    val country: String,

    @SerializedName("city")
    val city: String? = null,

    @SerializedName("category")
    val category: String? = null,

    @SerializedName("description")
    val description: String? = null,

    @SerializedName("image")
    val image: String? = null,

    @SerializedName("images")
    val images: List<String> = emptyList(),

    @SerializedName("price")
    val price: Double? = null,

    @SerializedName("priceMin")
    val priceMin: Double? = null,

    @SerializedName("priceMax")
    val priceMax: Double? = null,

    @SerializedName("rating")
    val rating: Double? = null,

    @SerializedName("aiRecommended")
    val aiRecommended: Boolean = false,

    @SerializedName("wishlisted")
    val wishlisted: Boolean = false,

    @SerializedName("createdAt")
    val createdAt: String? = null,

    @SerializedName("updatedAt")
    val updatedAt: String? = null
)