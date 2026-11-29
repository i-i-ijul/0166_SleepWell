package com.example.sleepwell.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.sleepwell.data.*

class SleepViewModel(private val auth: AuthRepository, private val sleep: SleepRepository) : BaseViewModel() {
    var me by mutableStateOf<User?>(null)
    var logs by mutableStateOf(listOf<Log>())
    var q by mutableStateOf("")
    var warning by mutableStateOf<Log?>(null)

    fun refreshMe() = exec({ auth.me() }) { me = it }
    fun loadLogs() = exec({ sleep.logs(q) }) { logs = it }
    fun search(text: String) { q = text; loadLogs() }

    fun saveLog(id: Int?, bed: String, wake: String, done: () -> Unit) =
        exec({ sleep.save(id, LogReq(bed, wake)) }) {
            warning = if (it.is_warning) it else null
            msg = "Tersimpan: +${it.points_earned} poin"; loadLogs(); refreshMe(); done()
        }
    fun deleteLog(id: Int) = exec({ sleep.delete(id) }) { msg = it.message; loadLogs(); refreshMe() }
    fun logout() = auth.logout()
}
