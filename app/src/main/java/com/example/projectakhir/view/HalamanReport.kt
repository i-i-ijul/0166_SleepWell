
package com.example.projectakhir.view

import android.content.Context
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Build
import android.os.Environment
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.projectakhir.R
import com.example.projectakhir.modeldata.DataReport
import com.example.projectakhir.viewmodel.PenyediaViewModel
import com.example.projectakhir.viewmodel.ReportViewModel
import java.io.File
import java.io.FileOutputStream
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanLaporan(
    navController: NavController? = null,
    viewModel: ReportViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    )
) {
    val uiState = viewModel.uiStateReport
    val context = LocalContext.current

    // Menyimpan sementara isi PDF sebelum pengguna memilih lokasi.
    var pdfUntukDisimpan by remember {
        mutableStateOf<ByteArray?>(null)
    }

    // Launcher untuk memilih lokasi dan nama file PDF.
    val simpanPdfLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument(
            "application/pdf"
        )
    ) { uri ->

        if (uri != null) {
            try {
                val pdfBytes = pdfUntukDisimpan

                if (pdfBytes != null) {
                    context.contentResolver
                        .openOutputStream(uri)
                        ?.use { output ->
                            output.write(pdfBytes)
                        }
                        ?: throw IllegalStateException(
                            "Tidak dapat membuka lokasi penyimpanan."
                        )

                    Toast.makeText(
                        context,
                        "PDF berhasil disimpan!",
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: Exception) {
                Toast.makeText(
                    context,
                    "Gagal menyimpan PDF: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        } else {
            Toast.makeText(
                context,
                "Penyimpanan PDF dibatalkan.",
                Toast.LENGTH_SHORT
            ).show()
        }

        pdfUntukDisimpan = null
    }

    var tampilDatePickerAwal by remember {
        mutableStateOf(false)
    }

    var tampilDatePickerAkhir by remember {
        mutableStateOf(false)
    }

    // Tanggal hari ini sebagai batas maksimal pemilihan tanggal.
    val tanggalHariIni = remember {
        LocalDate.now()
    }

    val batasTanggalHariIniMillis = remember(tanggalHariIni) {
        tanggalHariIni
            .atStartOfDay(ZoneOffset.UTC)
            .toInstant()
            .toEpochMilli()
    }

    // Hanya tanggal hari ini dan sebelumnya yang dapat dipilih.
    val batasTanggal = remember(batasTanggalHariIniMillis) {
        object : SelectableDates {

            override fun isSelectableDate(
                utcTimeMillis: Long
            ): Boolean {
                return utcTimeMillis <= batasTanggalHariIniMillis
            }

            override fun isSelectableYear(year: Int): Boolean {
                return year <= tanggalHariIni.year
            }
        }
    }

    val datePickerAwal = rememberDatePickerState(
        initialSelectedDateMillis = tanggalKeMillis(
            uiState.startDate
        ),
        yearRange = 1900..tanggalHariIni.year,
        selectableDates = batasTanggal
    )

    val datePickerAkhir = rememberDatePickerState(
        initialSelectedDateMillis = tanggalKeMillis(
            uiState.endDate
        ),
        yearRange = 1900..tanggalHariIni.year,
        selectableDates = batasTanggal
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(
                            R.string.report_title
                        )
                    )
                },
                navigationIcon = {
                    TextButton(
                        onClick = {
                            navController?.popBackStack()
                        }
                    ) {
                        Text(
                            stringResource(R.string.back)
                        )
                    }
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),

            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = stringResource(
                    R.string.report_description
                ),
                style = MaterialTheme.typography.bodyMedium
            )

            // Tanggal mulai.
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {

                OutlinedTextField(
                    value = uiState.startDate,
                    onValueChange = {},
                    readOnly = true,
                    label = {
                        Text(
                            stringResource(R.string.start_date)
                        )
                    },
                    placeholder = {
                        Text(
                            stringResource(
                                R.string.select_start_date
                            )
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .clickable {
                            tampilDatePickerAwal = true
                        }
                )
            }

            // Tanggal selesai.
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {

                OutlinedTextField(
                    value = uiState.endDate,
                    onValueChange = {},
                    readOnly = true,
                    label = {
                        Text(
                            stringResource(R.string.end_date)
                        )
                    },
                    placeholder = {
                        Text(
                            stringResource(
                                R.string.select_end_date
                            )
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .clickable {
                            tampilDatePickerAkhir = true
                        }
                )
            }

            // Tombol menampilkan laporan.
            Button(
                onClick = {
                    viewModel.getWeeklyReport()
                },
                enabled = !uiState.isLoading,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    stringResource(R.string.show_report)
                )
            }

            // Loading laporan.
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.padding(16.dp)
                )
            }

            // Pesan error.
            uiState.errorMessage?.let { pesan ->

                Text(
                    text = pesan,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            // Data laporan.
            uiState.dataReport?.let { report ->

                RingkasanLaporan(
                    report = report
                )

                // Tombol menyimpan laporan PDF.
                Button(
                    onClick = {
                        try {
                            val file = buatPdfLaporan(
                                context = context,
                                report = report
                            )

                            // Membaca file PDF menjadi ByteArray.
                            pdfUntukDisimpan = file.readBytes()

                            // Membuka dialog Save As Android.
                            simpanPdfLauncher.launch(
                                "Laporan_SleepWell_${report.start_date}_${report.end_date}.pdf"
                            )

                        } catch (e: Exception) {
                            Toast.makeText(
                                context,
                                "Gagal membuat PDF: ${e.message}",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        stringResource(R.string.save_report_pdf)
                    )
                }
            }
        }
    }

    // DatePicker tanggal mulai.
    if (tampilDatePickerAwal) {

        DatePickerDialog(
            onDismissRequest = {
                tampilDatePickerAwal = false
            },

            confirmButton = {
                TextButton(
                    onClick = {

                        datePickerAwal.selectedDateMillis?.let {
                                millis ->

                            viewModel.updateStartDate(
                                millisKeTanggal(millis)
                            )
                        }

                        tampilDatePickerAwal = false
                    }
                ) {
                    Text(
                        stringResource(R.string.confirm)
                    )
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        tampilDatePickerAwal = false
                    }
                ) {
                    Text(
                        stringResource(R.string.cancel)
                    )
                }
            }
        ) {
            DatePicker(
                state = datePickerAwal
            )
        }
    }

    // DatePicker tanggal selesai.
    if (tampilDatePickerAkhir) {

        DatePickerDialog(
            onDismissRequest = {
                tampilDatePickerAkhir = false
            },

            confirmButton = {
                TextButton(
                    onClick = {

                        datePickerAkhir.selectedDateMillis?.let {
                                millis ->

                            viewModel.updateEndDate(
                                millisKeTanggal(millis)
                            )
                        }

                        tampilDatePickerAkhir = false
                    }
                ) {
                    Text(
                        stringResource(R.string.confirm)
                    )
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        tampilDatePickerAkhir = false
                    }
                ) {
                    Text(
                        stringResource(R.string.cancel)
                    )
                }
            }
        ) {
            DatePicker(
                state = datePickerAkhir
            )
        }
    }
}


// ======================================================
// RINGKASAN LAPORAN
// ======================================================

@Composable
private fun RingkasanLaporan(
    report: DataReport
) {

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = stringResource(
                R.string.report_summary
            ),
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            text = "${report.start_date} - ${report.end_date}",
            style = MaterialTheme.typography.bodyMedium
        )

        // Ringkasan utama.
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Text(
                    text = stringResource(
                        R.string.total_sleep_records
                    )
                )

                Text(
                    text = report.total_records.toString(),
                    style = MaterialTheme.typography.headlineMedium
                )

                Text(
                    text = stringResource(
                        R.string.total_sleep_duration
                    )
                )

                Text(
                    text = formatDurasi(
                        report.total_duration_minutes
                    ),
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    text = stringResource(
                        R.string.average_sleep_duration
                    )
                )

                Text(
                    text = "${report.average_duration_hours} jam",
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    text = stringResource(
                        R.string.total_points
                    )
                )

                Text(
                    text = report.total_points.toString(),
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }

        // Kategori tidur.
        Text(
            text = stringResource(
                R.string.sleep_category_summary
            ),
            style = MaterialTheme.typography.titleMedium
        )

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Text(
                    "Kurang: ${report.category_summary.kurang}"
                )

                Text(
                    "Ideal: ${report.category_summary.ideal}"
                )

                Text(
                    "Berlebih: ${report.category_summary.berlebih}"
                )
            }
        }

        // Riwayat tidur.
        Text(
            text = stringResource(
                R.string.sleep_history
            ),
            style = MaterialTheme.typography.titleMedium
        )

        if (report.sleep_logs.isEmpty()) {

            Text(
                stringResource(
                    R.string.no_sleep_records
                )
            )

        } else {

            report.sleep_logs.forEach { sleep ->

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {

                        Text(
                            text = sleep.sleep_date,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            "Waktu tidur: ${sleep.bedtime}"
                        )

                        Text(
                            "Waktu bangun: ${sleep.wake_time}"
                        )

                        Text(
                            "Durasi: ${formatDurasi(sleep.duration_minutes)}"
                        )

                        Text(
                            "Kategori: ${sleep.sleep_category}"
                        )

                        Text(
                            "Poin: ${sleep.points_earned}"
                        )
                    }
                }
            }
        }
    }
}


// ======================================================
// KONVERSI TANGGAL
// ======================================================

// Mengubah YYYY-MM-DD menjadi millis untuk DatePicker.
@RequiresApi(Build.VERSION_CODES.O)
private fun tanggalKeMillis(
    tanggal: String
): Long? {

    return try {

        LocalDate.parse(tanggal)
            .atStartOfDay(ZoneOffset.UTC)
            .toInstant()
            .toEpochMilli()

    } catch (e: Exception) {
        null
    }
}


// Mengubah millis DatePicker menjadi YYYY-MM-DD.
@RequiresApi(Build.VERSION_CODES.O)
private fun millisKeTanggal(
    millis: Long
): String {

    return Instant.ofEpochMilli(millis)
        .atZone(ZoneOffset.UTC)
        .toLocalDate()
        .format(DateTimeFormatter.ISO_LOCAL_DATE)
}


// ======================================================
// FORMAT DURASI
// ======================================================

private fun formatDurasi(
    menit: Int
): String {

    val jam = menit / 60
    val sisaMenit = menit % 60

    return "${jam} jam ${sisaMenit} menit"
}


// ======================================================
// MEMBUAT FILE PDF LAPORAN
// ======================================================

@RequiresApi(Build.VERSION_CODES.FROYO)
private fun buatPdfLaporan(
    context: Context,
    report: DataReport
): File {

    val folder = context.getExternalFilesDir(
        Environment.DIRECTORY_DOCUMENTS
    ) ?: throw IllegalStateException(
        "Folder penyimpanan tidak tersedia."
    )

    if (!folder.exists()) {
        folder.mkdirs()
    }

    val namaFile =
        "Laporan_SleepWell_${report.start_date}_${report.end_date}.pdf"

    val file = File(
        folder,
        namaFile
    )

    val pdfDocument = PdfDocument()

    try {

        val pageInfo = PdfDocument.PageInfo.Builder(
            595,
            842,
            1
        ).create()

        val page = pdfDocument.startPage(pageInfo)
        val canvas = page.canvas

        val paint = Paint(
            Paint.ANTI_ALIAS_FLAG
        ).apply {
            textSize = 12f
        }

        var posisiY = 50f

        fun tulis(
            teks: String,
            ukuran: Float = 12f
        ) {

            paint.textSize = ukuran

            canvas.drawText(
                teks,
                40f,
                posisiY,
                paint
            )

            posisiY += ukuran + 12f
        }

        // Judul laporan.
        tulis(
            "LAPORAN TIDUR SLEEPWELL",
            20f
        )

        tulis(
            "Periode: ${report.start_date} - ${report.end_date}"
        )

        posisiY += 10f

        // Ringkasan tidur.
        tulis(
            "RINGKASAN TIDUR",
            16f
        )

        tulis(
            "Total catatan tidur: ${report.total_records}"
        )

        tulis(
            "Total durasi tidur: ${formatDurasi(report.total_duration_minutes)}"
        )

        tulis(
            "Rata-rata durasi: ${formatDurasi(report.average_duration_minutes)}"
        )

        tulis(
            "Total poin: ${report.total_points}"
        )

        posisiY += 10f

        // Kategori tidur.
        tulis(
            "KATEGORI TIDUR",
            16f
        )

        tulis(
            "Kurang: ${report.category_summary.kurang}"
        )

        tulis(
            "Ideal: ${report.category_summary.ideal}"
        )

        tulis(
            "Berlebih: ${report.category_summary.berlebih}"
        )

        posisiY += 10f

        // Riwayat tidur.
        tulis(
            "RIWAYAT TIDUR",
            16f
        )

        if (report.sleep_logs.isEmpty()) {

            tulis(
                "Tidak ada catatan tidur pada periode ini."
            )

        } else {

            report.sleep_logs.forEachIndexed { index, sleep ->

                tulis(
                    "${index + 1}. ${sleep.sleep_date}"
                )

                tulis(
                    "   Tidur: ${sleep.bedtime} | Bangun: ${sleep.wake_time}"
                )

                tulis(
                    "   Durasi: ${formatDurasi(sleep.duration_minutes)}"
                )

                tulis(
                    "   Kategori: ${sleep.sleep_category}"
                )

                tulis(
                    "   Poin: ${sleep.points_earned}"
                )

                posisiY += 5f
            }
        }

        pdfDocument.finishPage(page)

        // Menulis PDF ke penyimpanan sementara aplikasi.
        FileOutputStream(file).use { output ->
            pdfDocument.writeTo(output)
        }

        return file

    } finally {
        pdfDocument.close()
    }
}