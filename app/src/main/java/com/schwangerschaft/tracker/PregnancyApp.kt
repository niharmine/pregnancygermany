package com.schwangerschaft.tracker

import android.app.Application
import com.schwangerschaft.tracker.data.database.AppDatabase
import com.schwangerschaft.tracker.data.preferences.PreferencesManager
import com.schwangerschaft.tracker.data.repository.PregnancyRepository

class PregnancyApp : Application() {

    val database by lazy { AppDatabase.getDatabase(this) }

    val repository by lazy {
        PregnancyRepository(
            weightDao = database.weightDao(),
            symptomDao = database.symptomDao(),
            appointmentDao = database.appointmentDao(),
            kickSessionDao = database.kickSessionDao(),
            contractionDao = database.contractionDao(),
            checklistDao = database.checklistDao(),
            diaryDao = database.diaryDao(),
            bloodPressureDao = database.bloodPressureDao()
        )
    }

    val preferencesManager by lazy { PreferencesManager(this) }
}
