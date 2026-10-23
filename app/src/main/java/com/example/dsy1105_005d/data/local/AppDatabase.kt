package com.example.dsy1105_006d_lc7.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.dsy1105_006d_lc7.data.local.dao.LocationDao
import com.example.dsy1105_006d_lc7.data.local.dao.MovementDao
import com.example.dsy1105_006d_lc7.data.local.dao.ProductDao
import com.example.dsy1105_006d_lc7.data.local.dao.SupplierDao
import com.example.dsy1105_006d_lc7.data.local.entity.LocationEntity
import com.example.dsy1105_006d_lc7.data.local.entity.MovementEntity
import com.example.dsy1105_006d_lc7.data.local.entity.ProductEntity
import com.example.dsy1105_006d_lc7.data.local.entity.SupplierEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * Base de datos principal de la aplicación para Servicios Informáticos y Digitales.
 * Contiene las tablas: products, movements, locations, suppliers.
 * Precarga datos ficticios de demostración del rubro tecnológico/digital al crearse por primera vez.
 */
@Database(
    entities = [
        ProductEntity::class,
        MovementEntity::class,
        LocationEntity::class,
        SupplierEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun productDao(): ProductDao
    abstract fun movementDao(): MovementDao
    abstract fun locationDao(): LocationDao
    abstract fun supplierDao(): SupplierDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "servicios_digitales_db"
                )
                    .fallbackToDestructiveMigration()
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    /**
     * Callback para precargar datos ficticios de demostración
     * la primera vez que se crea la base de datos.
     */
    private class DatabaseCallback : Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {
                    populateDatabase(database)
                }
            }
        }

        private suspend fun populateDatabase(db: AppDatabase) {
            // ── Áreas de asignación / Asignación técnica ficticia ──
            val loc1 = db.locationDao().insert(LocationEntity(zona = "Área Desarrollo", estante = "Servidor Web", repisa = "Producción", posicion = "Nodo 1"))
            val loc2 = db.locationDao().insert(LocationEntity(zona = "Área Soporte", estante = "Mesa de Ayuda", repisa = "Soporte Remoto", posicion = "Puesto 1"))
            val loc3 = db.locationDao().insert(LocationEntity(zona = "Área Infraestructura", estante = "Rack Cloud", repisa = "Hosting & DB", posicion = "Nodo 2"))
            val loc4 = db.locationDao().insert(LocationEntity(zona = "Área Marketing", estante = "Campañas Digitales", repisa = "SEO / SEM", posicion = "Puesto 2"))

            // ── Proveedores / Partners tecnológicos ficticios ──
            val sup1 = db.supplierDao().insert(SupplierEntity(nombreFicticio = "AWS Cloud Hosting SpA", correoFicticio = "contacto@aws-cloud-partner.cl", telefonoFicticio = "+56 9 1111 2222"))
            val sup2 = db.supplierDao().insert(SupplierEntity(nombreFicticio = "Google Digital Services SA", correoFicticio = "soporte@google-digital-chile.cl", telefonoFicticio = "+56 9 3333 4444"))
            val sup3 = db.supplierDao().insert(SupplierEntity(nombreFicticio = "Sistemas & Dominios Tech Ltda", correoFicticio = "ventas@dominios-tech.cl", telefonoFicticio = "+56 9 5555 6666"))

            // ── Servicios informáticos y digitales ficticios ──
            val p1 = db.productDao().insert(ProductEntity(codigoInterno = "WEB-001", nombre = "Desarrollo de Sitio Web Pyme", descripcion = "Diseño y desarrollo web autoadministrable responsivo", categoria = "Desarrollo Web", cantidadDisponible = 10, existenciaMinima = 3, precioCompra = 180000.0, precioVenta = 350000.0, proveedorId = sup1, ubicacionId = loc1))
            db.productDao().insert(ProductEntity(codigoInterno = "WEB-002", nombre = "Mantenimiento y Actualización Web", descripcion = "Mantenimiento mensual, respaldos y parches de seguridad", categoria = "Desarrollo Web", cantidadDisponible = 15, existenciaMinima = 5, precioCompra = 40000.0, precioVenta = 85000.0, proveedorId = sup1, ubicacionId = loc1))
            val p3 = db.productDao().insert(ProductEntity(codigoInterno = "SOP-001", nombre = "Soporte Tecnológico Presencial / Remoto", descripcion = "Asistencia técnica integral para hardware y software", categoria = "Soporte Técnico", cantidadDisponible = 20, existenciaMinima = 8, precioCompra = 20000.0, precioVenta = 45000.0, proveedorId = sup2, ubicacionId = loc2))
            db.productDao().insert(ProductEntity(codigoInterno = "SOP-002", nombre = "Diagnóstico y Reparación de Equipos", descripcion = "Revisión técnica de computadores y servidores", categoria = "Soporte Técnico", cantidadDisponible = 12, existenciaMinima = 4, precioCompra = 15000.0, precioVenta = 35000.0, proveedorId = sup2, ubicacionId = loc2))
            db.productDao().insert(ProductEntity(codigoInterno = "HOS-001", nombre = "Hosting Servidor Cloud Anual", descripcion = "Plan de alojamiento en la nube con SSL e emails corporativos", categoria = "Hosting & Servidores", cantidadDisponible = 25, existenciaMinima = 10, precioCompra = 50000.0, precioVenta = 120000.0, proveedorId = sup1, ubicacionId = loc3))
            db.productDao().insert(ProductEntity(codigoInterno = "MKT-001", nombre = "Campaña Marketing Digital Google / Meta", descripcion = "Gestión de publicidad digital y posicionamiento SEO/SEM", categoria = "Marketing Digital", cantidadDisponible = 8, existenciaMinima = 3, precioCompra = 70000.0, precioVenta = 150000.0, proveedorId = sup3, ubicacionId = loc4))
            db.productDao().insert(ProductEntity(codigoInterno = "SEG-001", nombre = "Auditoría de Ciberseguridad Básica", descripcion = "Análisis de vulnerabilidades e informe de recomendaciones", categoria = "Soporte Técnico", cantidadDisponible = 5, existenciaMinima = 2, precioCompra = 90000.0, precioVenta = 200000.0, proveedorId = sup3, ubicacionId = loc2))

            // ── Solicitudes / Movimientos iniciales de demostración ──
            db.movementDao().insert(
                MovementEntity(
                    tipo = "ingreso",
                    productoId = p1,
                    cantidad = 1,
                    fechaHora = System.currentTimeMillis() - 86400000,
                    motivo = "Alta de servicio Desarrollo Web Pyme para cliente Demo",
                    prioridad = "Alta",
                    estadoSolicitud = "En Proceso",
                    responsableTecnico = "trabajador 1",
                    existenciaAnterior = 10,
                    existenciaResultante = 9
                )
            )
            db.movementDao().insert(
                MovementEntity(
                    tipo = "venta",
                    productoId = p3,
                    cantidad = 1,
                    fechaHora = System.currentTimeMillis() - 43200000,
                    motivo = "Solicitud de asistencia técnica remota urgencia red",
                    prioridad = "Media",
                    estadoSolicitud = "Pendiente",
                    responsableTecnico = "trabajador 1",
                    existenciaAnterior = 20,
                    existenciaResultante = 19
                )
            )
        }
    }
}
