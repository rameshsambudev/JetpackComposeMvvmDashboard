package com.example.mfcompose.navigation

sealed class Routes(val route: String) {
    data object Login : Routes("login")
    data object Signup : Routes("signup")
    data object Kyc : Routes("kyc")
    data object Dashboard : Routes("dashboard")
}
