package com.triplink.app.data.local

import androidx.room.*
import com.google.gson.annotations.SerializedName


@Entity(tableName = "tokens")
data class Token(
    @PrimaryKey
    val id: Int = 1,

    @SerializedName("accessToken")
    val accessToken: String,

    @SerializedName("refreshToken")
    val refreshToken: String? = null,

    @SerializedName("expiresIn")
    val expiresIn: Long? = null,

    @SerializedName("tokenType")
    val tokenType: String? = "Bearer"
)

@Dao
interface TokenDao {
    @Query("SELECT * FROM tokens LIMIT 1")
    suspend fun getToken(): Token?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertToken(token: Token)

    @Query("DELETE FROM tokens")
    suspend fun deleteToken()
}