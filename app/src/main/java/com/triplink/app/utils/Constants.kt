package com.triplink.app.utils

object Constants {
    const val BASE_URL = "http://127.0.0.1:8000/"
    const val REQUEST_TIMEOUT = 30L

    // Database
    const val DATABASE_NAME = "triplink_database"

    // Shared Preferences Keys
    const val PREF_TOKEN = "token"
    const val PREF_USER = "user"
    const val PREF_IS_LOGGED_IN = "is_logged_in"
    const val PREF_USER_ID = "user_id"

    // API Endpoints
    const val ENDPOINT_LOGIN = "api/login"
    const val ENDPOINT_REGISTER = "api/register"
    const val ENDPOINT_LOGOUT = "api/logout"
    const val ENDPOINT_FORGOT_PASSWORD = "api/forgot-password"
    const val ENDPOINT_RESET_PASSWORD = "api/reset-password"
    const val ENDPOINT_RESEND_VERIFICATION = "api/resend-verification"

    // Destinations
    const val ENDPOINT_DESTINATIONS = "api/destinations"
    const val ENDPOINT_DESTINATIONS_POPULAR = "api/destinations/popular"
    const val ENDPOINT_DESTINATIONS_RECOMMENDED = "api/destinations/recommended"
    const val ENDPOINT_WISHLIST = "api/wishlist"

    // Admin
    const val ENDPOINT_ADMIN_STATS = "api/admin/stats"
    const val ENDPOINT_ADMIN_USERS = "api/admin/users"
    const val ENDPOINT_ADMIN_DESTINATIONS = "api/admin/destinations"
}