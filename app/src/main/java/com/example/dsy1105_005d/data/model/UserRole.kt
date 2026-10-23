package com.example.dsy1105_006d_lc7.data.model

/**
 * Roles de usuario admitidos en el sistema:
 * - ADMIN: Administrador / Propietario (acceso total a funciones y datos sensibles).
 * - SELLER: Vendedor / Operador (acceso restringido a consultas, ventas e ingresos).
 * - CLIENT: Cliente / Solicitante (acceso para consulta de productos/servicios y seguimiento de solicitudes).
 */
enum class UserRole {
    ADMIN,
    SELLER,
    CLIENT
}
