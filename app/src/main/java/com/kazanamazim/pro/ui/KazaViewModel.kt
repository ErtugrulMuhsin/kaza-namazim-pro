package com.kazanamazim.pro.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.kazanamazim.pro.data.AppDatabase
import com.kazanamazim.pro.data.KazaNamaz
import com.kazanamazim.pro.data.NotificationFrequency
import com.kazanamazim.pro.data.PreferencesManager
import com.kazanamazim.pro.worker.NotificationWorker
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class KazaViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).kazaDao()
    private val prefs = PreferencesManager(application)

    private val _kazaState = MutableStateFlow(KazaNamaz())
    val kazaState: StateFlow<KazaNamaz> = _kazaState.asStateFlow()

    private val _isFirstLaunch = MutableStateFlow(prefs.isFirstLaunch)
    val isFirstLaunch: StateFlow<Boolean> = _isFirstLaunch.asStateFlow()

    private val _isDarkTheme = MutableStateFlow(prefs.isDarkTheme)
    val isDarkTheme: StateFlow<Boolean> = _isDarkTheme.asStateFlow()

    private val _notificationFrequency = MutableStateFlow(prefs.notificationFrequency)
    val notificationFrequency: StateFlow<NotificationFrequency> = _notificationFrequency.asStateFlow()

    init {
        viewModelScope.launch {
            dao.getKaza().collect { kaza ->
                if (kaza == null) {
                    dao.insertKaza(KazaNamaz())
                } else {
                    _kazaState.value = kaza
                }
            }
        }
    }

    fun toggleTheme() {
        val newValue = !_isDarkTheme.value
        prefs.isDarkTheme = newValue
        _isDarkTheme.value = newValue
    }

    fun saveNotificationPreference(frequency: NotificationFrequency) {
        prefs.notificationFrequency = frequency
        _notificationFrequency.value = frequency

        if (prefs.isFirstLaunch) {
            prefs.isFirstLaunch = false
            _isFirstLaunch.value = false
        }

        val hours = when (frequency) {
            NotificationFrequency.ONCE_A_DAY -> 24L
            NotificationFrequency.TWICE_A_DAY -> 12L
            NotificationFrequency.ONCE_A_WEEK -> 168L
            NotificationFrequency.TWICE_A_WEEK -> 84L
            NotificationFrequency.ONCE_A_MONTH -> 720L
            NotificationFrequency.NONE -> 0L
        }
        if (hours > 0) {
            NotificationWorker.scheduleNotification(getApplication(), hours)
        } else {
            NotificationWorker.cancelNotification(getApplication())
        }
    }

    fun upSabah() { updateKaza { it.copy(sabah = it.sabah + 1) } }
    fun downSabah() { updateKaza { it.copy(sabah = maxOf(0, it.sabah - 1), sabah_k = it.sabah_k + 1) } }
    fun delSabah() { updateKaza { it.copy(sabah = maxOf(0, it.sabah - 1)) } }

    fun upOgle() { updateKaza { it.copy(ogle = it.ogle + 1) } }
    fun downOgle() { updateKaza { it.copy(ogle = maxOf(0, it.ogle - 1), ogle_k = it.ogle_k + 1) } }
    fun delOgle() { updateKaza { it.copy(ogle = maxOf(0, it.ogle - 1)) } }

    fun upIkindi() { updateKaza { it.copy(ikindi = it.ikindi + 1) } }
    fun downIkindi() { updateKaza { it.copy(ikindi = maxOf(0, it.ikindi - 1), ikindi_k = it.ikindi_k + 1) } }
    fun delIkindi() { updateKaza { it.copy(ikindi = maxOf(0, it.ikindi - 1)) } }

    fun upAksam() { updateKaza { it.copy(aksam = it.aksam + 1) } }
    fun downAksam() { updateKaza { it.copy(aksam = maxOf(0, it.aksam - 1), aksam_k = it.aksam_k + 1) } }
    fun delAksam() { updateKaza { it.copy(aksam = maxOf(0, it.aksam - 1)) } }

    fun upYatsi() { updateKaza { it.copy(yatsi = it.yatsi + 1) } }
    fun downYatsi() { updateKaza { it.copy(yatsi = maxOf(0, it.yatsi - 1), yatsi_k = it.yatsi_k + 1) } }
    fun delYatsi() { updateKaza { it.copy(yatsi = maxOf(0, it.yatsi - 1)) } }

    fun upVitir() { updateKaza { it.copy(vitir = it.vitir + 1) } }
    fun downVitir() { updateKaza { it.copy(vitir = maxOf(0, it.vitir - 1), vitir_k = it.vitir_k + 1) } }
    fun delVitir() { updateKaza { it.copy(vitir = maxOf(0, it.vitir - 1)) } }

    fun setAllKazas(days: Int) {
        updateKaza {
            it.copy(
                sabah = days,
                ogle = days,
                ikindi = days,
                aksam = days,
                yatsi = days,
                vitir = days,
                sabah_k = 0,
                ogle_k = 0,
                ikindi_k = 0,
                aksam_k = 0,
                yatsi_k = 0,
                vitir_k = 0
            )
        }
    }

    private fun updateKaza(update: (KazaNamaz) -> KazaNamaz) {
        viewModelScope.launch {
            val newState = update(_kazaState.value)
            dao.updateKaza(newState)
        }
    }
}
