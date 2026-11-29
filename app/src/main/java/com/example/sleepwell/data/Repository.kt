package com.example.sleepwell.data

import android.content.Context
import java.io.File

class AuthRepository(private val api: Api = Net.api) {
    suspend fun login(email: String, pw: String) =
        call { api.login(mapOf("email" to email, "password" to pw)) }.onSuccess { Session.save(it.token, it.refresh_token) }
    suspend fun register(nama: String, email: String, pw: String) =
        call { api.register(mapOf("nama" to nama, "email" to email, "password" to pw)) }
    suspend fun me() = call { api.me() }
    fun logout() = Session.save(null, null)
}

class SleepRepository(private val api: Api = Net.api) {
    suspend fun logs(q: String) = call { api.logs(q) }
    suspend fun save(id: Int?, req: LogReq) = call { if (id == null) api.addLog(req) else api.editLog(id, req) }
    suspend fun delete(id: Int) = call { api.delLog(id) }
    suspend fun weeklyReport(start: String) = call { api.report(start) }
}

class ShopRepository(private val api: Api = Net.api) {
    suspend fun products(q: String) = call { api.products(q) }
    suspend fun redeem(id: Int) = call { api.redeem(mapOf("id_product" to id)) }
    suspend fun history() = call { api.history() }
}

// File Storage: simpan & baca laporan mingguan sebagai file teks lokal (filesDir aplikasi).
class ReportFileStore(private val ctx: Context) {
    private fun file(start: String) = File(ctx.filesDir, "laporan_$start.txt")

    fun save(r: Report): String {
        file(r.start).writeText(buildString {
            appendLine("Laporan Tidur ${r.start} s/d ${r.end}")
            appendLine("Rata-rata: ${r.avg_minutes / 60}j ${r.avg_minutes % 60}m | Poin: ${r.total_points} | Catatan: ${r.total_logs}")
            r.days.forEach { appendLine("${it.sleep_date}  ${it.duration_minutes} menit  ${it.sleep_category}  +${it.points_earned}") }
        })
        return file(r.start).name
    }
    fun read(start: String): String? = file(start).takeIf { it.exists() }?.readText()
}
