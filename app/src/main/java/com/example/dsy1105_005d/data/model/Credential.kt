package com.example.dsy1105_006d_lc7.data.model

/**
 * Credenciales para autenticación con asignación de rol.
 */
data class Credential(
    val username: String,
    val password: String,
    val role: UserRole
) {
    companion object {
        val Admin = Credential(username = "admin", password = "123", role = UserRole.ADMIN)
        val Seller = Credential(username = "trabajador", password = "123", role = UserRole.SELLER)
        val Client = Credential(username = "cliente", password = "123", role = UserRole.CLIENT)
    }
}