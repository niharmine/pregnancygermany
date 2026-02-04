package com.schwangerschaft.tracker.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.schwangerschaft.tracker.data.dao.*
import com.schwangerschaft.tracker.data.entity.*

@Database(
    entities = [
        WeightEntry::class,
        SymptomEntry::class,
        Appointment::class,
        KickSession::class,
        Contraction::class,
        ChecklistItem::class,
        DiaryEntry::class,
        BloodPressureEntry::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun weightDao(): WeightDao
    abstract fun symptomDao(): SymptomDao
    abstract fun appointmentDao(): AppointmentDao
    abstract fun kickSessionDao(): KickSessionDao
    abstract fun contractionDao(): ContractionDao
    abstract fun checklistDao(): ChecklistDao
    abstract fun diaryDao(): DiaryDao
    abstract fun bloodPressureDao(): BloodPressureDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "schwangerschaft_tracker_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
