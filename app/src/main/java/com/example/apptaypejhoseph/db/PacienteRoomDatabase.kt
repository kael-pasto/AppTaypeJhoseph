package com.example.apptaypejhoseph.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.apptaypejhoseph.db.dao.PacienteDao
import com.example.apptaypejhoseph.db.entity.PacienteEntity

@Database(entities = [PacienteEntity::class], version = 1, exportSchema = false)
abstract class PacienteRoomDatabase : RoomDatabase() {

    abstract fun pacienteDao(): PacienteDao

    companion object {
        @Volatile
        private var INSTANCE: PacienteRoomDatabase? = null

        fun getDatabase(context: Context): PacienteRoomDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PacienteRoomDatabase::class.java,
                    "bdd18159"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}