package com.example.a04_deber01.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.a04_deber01.data.model.Jugador
import com.example.a04_deber01.data.model.Facultad

@Database(
    entities = [Facultad::class, Jugador::class],
    version = 3,
    exportSchema = false
)
abstract class UniversidadDatabase : RoomDatabase() {

    abstract fun facultadDao(): EquipoDao
    abstract fun carreraDao(): JugadorDao

    companion object {
        @Volatile
        private var INSTANCE: UniversidadDatabase? = null


        fun getDatabase(context: Context): UniversidadDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    UniversidadDatabase::class.java,
                    "universidad_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
