package com.schwangerschaft.tracker.data.repository

import com.schwangerschaft.tracker.data.dao.*
import com.schwangerschaft.tracker.data.entity.*
import kotlinx.coroutines.flow.Flow

class PregnancyRepository(
    private val weightDao: WeightDao,
    private val symptomDao: SymptomDao,
    private val appointmentDao: AppointmentDao,
    private val kickSessionDao: KickSessionDao,
    private val contractionDao: ContractionDao,
    private val checklistDao: ChecklistDao,
    private val diaryDao: DiaryDao,
    private val bloodPressureDao: BloodPressureDao
) {
    // Weight
    val allWeightEntries: Flow<List<WeightEntry>> = weightDao.getAllEntries()
    val allWeightEntriesAsc: Flow<List<WeightEntry>> = weightDao.getAllEntriesAsc()
    val latestWeight: Flow<WeightEntry?> = weightDao.getLatestEntry()

    suspend fun insertWeight(entry: WeightEntry) = weightDao.insert(entry)
    suspend fun updateWeight(entry: WeightEntry) = weightDao.update(entry)
    suspend fun deleteWeight(entry: WeightEntry) = weightDao.delete(entry)

    // Symptoms
    val allSymptoms: Flow<List<SymptomEntry>> = symptomDao.getAllEntries()
    val allSymptomNames: Flow<List<String>> = symptomDao.getAllSymptomNames()

    fun getSymptomsByWeek(week: Int) = symptomDao.getEntriesByWeek(week)
    fun getSymptomsByDateRange(start: Long, end: Long) = symptomDao.getEntriesByDateRange(start, end)
    suspend fun insertSymptom(entry: SymptomEntry) = symptomDao.insert(entry)
    suspend fun deleteSymptom(entry: SymptomEntry) = symptomDao.delete(entry)

    // Appointments
    val allAppointments: Flow<List<Appointment>> = appointmentDao.getAllAppointments()

    fun getUpcomingAppointments(now: Long) = appointmentDao.getUpcomingAppointments(now)
    fun getPastAppointments(now: Long) = appointmentDao.getPastAppointments(now)
    suspend fun insertAppointment(appointment: Appointment) = appointmentDao.insert(appointment)
    suspend fun updateAppointment(appointment: Appointment) = appointmentDao.update(appointment)
    suspend fun deleteAppointment(appointment: Appointment) = appointmentDao.delete(appointment)

    // Kick Sessions
    val allKickSessions: Flow<List<KickSession>> = kickSessionDao.getAllSessions()
    val latestKickSession: Flow<KickSession?> = kickSessionDao.getLatestSession()

    fun getKickSessionsForDay(start: Long, end: Long) = kickSessionDao.getSessionsForDay(start, end)
    suspend fun insertKickSession(session: KickSession) = kickSessionDao.insert(session)
    suspend fun updateKickSession(session: KickSession) = kickSessionDao.update(session)

    // Contractions
    val allContractions: Flow<List<Contraction>> = contractionDao.getAllContractions()
    val recentContractions: Flow<List<Contraction>> = contractionDao.getRecentContractions()

    suspend fun insertContraction(contraction: Contraction) = contractionDao.insert(contraction)
    suspend fun updateContraction(contraction: Contraction) = contractionDao.update(contraction)
    suspend fun deleteAllContractions() = contractionDao.deleteAll()

    // Checklist
    val allChecklistItems: Flow<List<ChecklistItem>> = checklistDao.getAllItems()

    fun getChecklistByCategory(category: String) = checklistDao.getItemsByCategory(category)
    fun getCheckedCount(category: String) = checklistDao.getCheckedCount(category)
    fun getTotalCount(category: String) = checklistDao.getTotalCount(category)
    suspend fun insertChecklistItem(item: ChecklistItem) = checklistDao.insert(item)
    suspend fun insertChecklistItems(items: List<ChecklistItem>) = checklistDao.insertAll(items)
    suspend fun updateChecklistItem(item: ChecklistItem) = checklistDao.update(item)
    suspend fun updateCheckedState(id: Long, checked: Boolean) = checklistDao.updateCheckedState(id, checked)
    suspend fun deleteChecklistItem(item: ChecklistItem) = checklistDao.delete(item)
    suspend fun checklistCount() = checklistDao.count()

    // Diary
    val allDiaryEntries: Flow<List<DiaryEntry>> = diaryDao.getAllEntries()

    fun getDiaryByWeek(week: Int) = diaryDao.getEntriesByWeek(week)
    suspend fun insertDiary(entry: DiaryEntry) = diaryDao.insert(entry)
    suspend fun updateDiary(entry: DiaryEntry) = diaryDao.update(entry)
    suspend fun deleteDiary(entry: DiaryEntry) = diaryDao.delete(entry)

    // Blood Pressure
    val allBloodPressure: Flow<List<BloodPressureEntry>> = bloodPressureDao.getAllEntries()
    val latestBloodPressure: Flow<BloodPressureEntry?> = bloodPressureDao.getLatestEntry()

    suspend fun insertBloodPressure(entry: BloodPressureEntry) = bloodPressureDao.insert(entry)
    suspend fun deleteBloodPressure(entry: BloodPressureEntry) = bloodPressureDao.delete(entry)
}
