
package com.example.projectakhir.uicontroller.view

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projectakhir.R
import com.example.projectakhir.modeldata.DataSleep
import com.example.projectakhir.uicontroller.SleepWellTopAppBar
import com.example.projectakhir.uicontroller.route.DestinasiDetailSleep
import com.example.projectakhir.utils.SleepDateFormatter
import com.example.projectakhir.viewmodel.DetailSleepUiState
import com.example.projectakhir.viewmodel.DetailSleepViewModel
import com.example.projectakhir.viewmodel.PenyediaViewModel
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HalamanDetailSleep(
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailSleepViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    )
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            SleepWellTopAppBar(
                titleRes = DestinasiDetailSleep.titleRes,
                canNavigateBack = true,
                navigateUp = navigateBack
            )
        },
        modifier = modifier
    ) { innerPadding ->

        BodyDetailSleep(
            uiState = uiState,
            retryAction = { viewModel.getSatuSleep() },
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
private fun BodyDetailSleep(
    uiState: DetailSleepUiState,
    retryAction: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when {
            uiState.isLoading -> {
                CircularProgressIndicator()
            }

            uiState.isError -> {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = uiState.errorMessage
                            ?: stringResource(R.string.sleep_detail_failed),
                        color = MaterialTheme.colorScheme.error
                    )

                    Button(onClick = retryAction) {
                        Text(stringResource(R.string.retry))
                    }
                }
            }

            uiState.detailSleep != null -> {
                DetailDataSleep(
                    sleep = uiState.detailSleep,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
private fun DetailDataSleep(
    sleep: DataSleep,
    modifier: Modifier = Modifier
) {
    val tanggalTidur = SleepDateFormatter.formatDate(
        LocalDate.parse(sleep.sleep_date)
    )

    val waktuMulai = formatWaktuLokal(sleep.bedtime)
    val waktuBangun = formatWaktuLokal(sleep.wake_time)

    val kategori = when (sleep.sleep_category) {
        "Kurang" -> stringResource(R.string.category_less)
        "Ideal" -> stringResource(R.string.category_ideal)
        "Berlebih" -> stringResource(R.string.category_excess)
        else -> sleep.sleep_category
    }

    val pesanPeringatan = when (sleep.sleep_category) {
        "Kurang" -> stringResource(R.string.warning_sleep_less)
        "Berlebih" -> stringResource(R.string.warning_sleep_excess)
        else -> null
    }

    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            BarisDetailSleep(
                labelResID = R.string.sleep_date,
                itemDetail = tanggalTidur
            )

            BarisDetailSleep(
                labelResID = R.string.bedtime,
                itemDetail = waktuMulai
            )

            BarisDetailSleep(
                labelResID = R.string.wake_time,
                itemDetail = waktuBangun
            )

            BarisDetailSleep(
                labelResID = R.string.duration_minutes,
                itemDetail = sleep.duration_minutes.toString()
            )

            BarisDetailSleep(
                labelResID = R.string.sleep_category,
                itemDetail = kategori
            )

            if (sleep.is_warning && pesanPeringatan != null) {
                Text(
                    text = pesanPeringatan,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            BarisDetailSleep(
                labelResID = R.string.points_earned,
                itemDetail = sleep.points_earned.toString()
            )
        }
    }
}

@Composable
private fun BarisDetailSleep(
    labelResID: Int,
    itemDetail: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(labelResID),
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = itemDetail,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
private fun formatWaktuLokal(waktuUtc: String): String {
    val waktuLokal = Instant.parse(waktuUtc)
        .atZone(ZoneId.systemDefault())
        .toLocalDateTime()

    return SleepDateFormatter.formatTime(waktuLokal)
}
