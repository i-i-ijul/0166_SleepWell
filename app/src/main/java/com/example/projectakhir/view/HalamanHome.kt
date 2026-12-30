
package com.example.projectakhir.view

import android.os.Build
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.NightsStay
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.projectakhir.R
import com.example.projectakhir.uicontroller.route.DestinasiEntrySleep
import com.example.projectakhir.uicontroller.route.DestinasiHomeUser
import com.example.projectakhir.uicontroller.route.DestinasiLogin
import com.example.projectakhir.uicontroller.route.DestinasiProduk
import com.example.projectakhir.uicontroller.route.DestinasiReport
import com.example.projectakhir.viewmodel.HomeViewModel
import com.example.projectakhir.viewmodel.LogoutViewModel
import com.example.projectakhir.viewmodel.PenyediaViewModel
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HalamanHome(
    navController: NavHostController,
    viewModel: HomeViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    ),
    logoutViewModel: LogoutViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    )
) {
    val uiState by viewModel.uiState.collectAsState()
    val logoutUiState by logoutViewModel.uiState.collectAsState()

    val context = LocalContext.current

    var showLogoutDialog by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(Unit) {
        viewModel.loadHome()
    }

    // NAVIGASI SETELAH LOGOUT
    LaunchedEffect(logoutUiState.isLogoutSuccess) {
        if (logoutUiState.isLogoutSuccess) {

            logoutUiState.warningMessage?.let { message ->
                Toast.makeText(
                    context,
                    message,
                    Toast.LENGTH_LONG
                ).show()
            }

            logoutViewModel.resetLogoutState()

            navController.navigate(DestinasiLogin.route) {
                popUpTo(DestinasiHomeUser.route) {
                    inclusive = true
                }
                launchSingleTop = true
            }
        }
    }

    Scaffold { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // HEADER BERANDA DAN AKSI
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {

                    Text(
                        text = stringResource(R.string.home_user),
                        modifier = Modifier.weight(1f),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )

                    // MUAT ULANG
                    TextButton(
                        onClick = {
                            viewModel.loadHome()
                        },
                        enabled = !uiState.isLoading &&
                                !logoutUiState.isLoading
                    ) {
                        Text("Muat Ulang")
                    }

                    // LOGOUT
                    TextButton(
                        onClick = {
                            showLogoutDialog = true
                        },
                        enabled = !logoutUiState.isLoading
                    ) {
                        if (logoutUiState.isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(16.dp),
                                strokeWidth = 2.dp
                            )
                        } else {
                            Text("Logout")
                        }
                    }
                }

                uiState.user?.let { user ->
                    Text(
                        text = stringResource(
                            R.string.hello_user,
                            user.nama
                        ),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // RINGKASAN TIDUR
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = stringResource(R.string.sleep_summary),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        when {
                            uiState.isLoading -> {
                                CircularProgressIndicator(
                                    modifier = Modifier.align(
                                        Alignment.CenterHorizontally
                                    )
                                )
                            }

                            uiState.latestSleep != null -> {
                                val sleep = uiState.latestSleep!!

                                Text(
                                    text = stringResource(R.string.latest_sleep),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold
                                )

                                Text(
                                    text = sleep.sleep_date,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                Text(
                                    text = formatDurasiTidur(
                                        sleep.duration_minutes
                                    ),
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = stringResource(
                                        R.string.sleep_category_label,
                                        getKategoriTidur(sleep.sleep_category)
                                    ),
                                    style = MaterialTheme.typography.bodyMedium
                                )

                                // WAKTU TIDUR DAN BANGUN
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = stringResource(R.string.bedtime),
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )

                                        Text(
                                            text = formatWaktuTidur(sleep.bedtime),
                                            style = MaterialTheme.typography.bodyLarge,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }

                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = stringResource(R.string.wake_time),
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )

                                        Text(
                                            text = formatWaktuTidur(sleep.wake_time),
                                            style = MaterialTheme.typography.bodyLarge,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }

                                // POIN DIPEROLEH
                                Column(
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = stringResource(R.string.points_earned),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )

                                    Text(
                                        text = "${sleep.points_earned}",
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }

                                if (sleep.is_warning) {
                                    Text(
                                        text = stringResource(R.string.sleep_warning),
                                        color = MaterialTheme.colorScheme.error,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }

                            else -> {
                                Text(
                                    text = stringResource(R.string.no_sleep_history),
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }

                        uiState.errorMessage?.let { message ->
                            Text(
                                text = message,
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }

            // TOTAL POIN
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = stringResource(R.string.total_points),
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "${uiState.user?.total_poin ?: 0}",
                        style = MaterialTheme.typography.displayMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = stringResource(R.string.points_label),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            // MENU UTAMA
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = stringResource(R.string.main_menu),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                MenuHome(
                    icon = {
                        Icon(
                            imageVector = Icons.Outlined.NightsStay,
                            contentDescription = null,
                            modifier = Modifier.size(32.dp)
                        )
                    },
                    title = stringResource(R.string.entry_sleep),
                    description = stringResource(R.string.entry_sleep_description),
                    onClick = {
                        navController.navigate(DestinasiEntrySleep.route)
                    }
                )

                MenuHome(
                    icon = {
                        Icon(
                            imageVector = Icons.Outlined.ShoppingBag,
                            contentDescription = null,
                            modifier = Modifier.size(32.dp)
                        )
                    },
                    title = stringResource(R.string.product_catalog),
                    description = stringResource(R.string.product_catalog_description),
                    onClick = {
                        navController.navigate(DestinasiProduk.route)
                    }
                )

                MenuHome(
                    icon = {
                        Icon(
                            imageVector = Icons.Outlined.BarChart,
                            contentDescription = null,
                            modifier = Modifier.size(32.dp)
                        )
                    },
                    title = stringResource(R.string.weekly_report),
                    description = stringResource(R.string.weekly_report_description),
                    onClick = {
                        navController.navigate(DestinasiReport.route)
                    }
                )
            }
        }
    }

    // DIALOG KONFIRMASI LOGOUT
    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = {
                if (!logoutUiState.isLoading) {
                    showLogoutDialog = false
                }
            },
            title = {
                Text("Konfirmasi Logout")
            },
            text = {
                Text("Apakah kamu yakin ingin keluar dari akun SleepWell?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                        logoutViewModel.logout()
                    },
                    enabled = !logoutUiState.isLoading
                ) {
                    Text("Logout")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                    },
                    enabled = !logoutUiState.isLoading
                ) {
                    Text("Batal")
                }
            }
        )
    }
}

@Composable
private fun MenuHome(
    icon: @Composable () -> Unit,
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            icon()

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            OutlinedButton(
                onClick = onClick
            ) {
                Text(stringResource(R.string.open_menu))
            }
        }
    }
}

private fun formatDurasiTidur(minutes: Int): String {
    val jam = minutes / 60
    val menit = minutes % 60

    return "${jam} jam ${menit} menit"
}

@RequiresApi(Build.VERSION_CODES.O)
private fun formatWaktuTidur(waktu: String): String {
    return try {
        Instant.parse(waktu)
            .atZone(ZoneId.systemDefault())
            .format(DateTimeFormatter.ofPattern("HH:mm"))
    } catch (e: Exception) {
        waktu
    }
}

@Composable
private fun getKategoriTidur(kategori: String): String {
    return when (kategori.lowercase()) {
        "kurang", "less" -> stringResource(R.string.category_less)
        "ideal" -> stringResource(R.string.category_ideal)
        "berlebih", "excess" -> stringResource(R.string.category_excess)
        else -> kategori
    }
}
