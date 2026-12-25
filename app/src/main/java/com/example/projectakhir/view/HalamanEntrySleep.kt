
package com.example.projectakhir.uicontroller.view

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.material3.SelectableDates
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.projectakhir.R
import com.example.projectakhir.viewmodel.PenyediaViewModel
import com.example.projectakhir.viewmodel.SleepViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlinx.coroutines.launch

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanEntrySleep(
    navController: NavController,
    viewModel: SleepViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    )
) {
    val uiState = viewModel.uiStateSleep
    val detailSleep = uiState.detailSleep
    val scope = rememberCoroutineScope()

    var tampilDatePicker by remember { mutableStateOf(false) }
    var tampilBedtimePicker by remember { mutableStateOf(false) }
    var tampilWakeTimePicker by remember { mutableStateOf(false) }

    // Date Picker: hanya mengizinkan tanggal sampai hari ini.
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = null,
        yearRange = 1900..Calendar.getInstance().get(Calendar.YEAR),
        selectableDates = object : SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                val today = Calendar.getInstance()

                val todayUtc = Calendar.getInstance(
                    TimeZone.getTimeZone("UTC")
                ).apply {
                    set(Calendar.YEAR, today.get(Calendar.YEAR))
                    set(Calendar.MONTH, today.get(Calendar.MONTH))
                    set(
                        Calendar.DAY_OF_MONTH,
                        today.get(Calendar.DAY_OF_MONTH)
                    )
                    set(Calendar.HOUR_OF_DAY, 0)
                    set(Calendar.MINUTE, 0)
                    set(Calendar.SECOND, 0)
                    set(Calendar.MILLISECOND, 0)
                }.timeInMillis

                return utcTimeMillis <= todayUtc
            }
        }
    )

    val bedtimePickerState = rememberTimePickerState(
        is24Hour = true
    )

    val wakeTimePickerState = rememberTimePickerState(
        is24Hour = true
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.entry_sleep))
                },
                navigationIcon = {
                    TextButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Text(stringResource(R.string.back))
                    }
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = stringResource(R.string.entry_sleep_description),
                style = MaterialTheme.typography.bodyMedium
            )

            // Tanggal tidur
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = detailSleep.sleep_date,
                    onValueChange = {},
                    readOnly = true,
                    label = {
                        Text(stringResource(R.string.sleep_date))
                    },
                    placeholder = {
                        Text(stringResource(R.string.input_sleep_date))
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .clickable {
                            tampilDatePicker = true
                        }
                )
            }

            // Waktu mulai tidur
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = detailSleep.bedtime,
                    onValueChange = {},
                    readOnly = true,
                    label = {
                        Text(stringResource(R.string.bedtime))
                    },
                    placeholder = {
                        Text(stringResource(R.string.input_bedtime))
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .clickable {
                            tampilBedtimePicker = true
                        }
                )
            }

            // Waktu bangun
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = detailSleep.wake_time,
                    onValueChange = {},
                    readOnly = true,
                    label = {
                        Text(stringResource(R.string.wake_time))
                    },
                    placeholder = {
                        Text(stringResource(R.string.input_wake_time))
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .clickable {
                            tampilWakeTimePicker = true
                        }
                )
            }

            if (viewModel.errorMessage != null) {
                Text(
                    text = viewModel.errorMessage.orEmpty(),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    scope.launch {
                        val berhasil = viewModel.addSleep()

                        if (berhasil) {
                            navController.popBackStack()
                        }
                    }
                },
                enabled = uiState.isEntryValid && !viewModel.isSaving,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (viewModel.isSaving) {
                        stringResource(R.string.loading)
                    } else {
                        stringResource(R.string.save)
                    }
                )
            }
        }
    }

    // Date Picker
    if (tampilDatePicker) {
        DatePickerDialog(
            onDismissRequest = {
                tampilDatePicker = false
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            val formatter = SimpleDateFormat(
                                "yyyy-MM-dd",
                                Locale.US
                            ).apply {
                                timeZone = TimeZone.getTimeZone("UTC")
                            }

                            val tanggal = formatter.format(Date(millis))

                            viewModel.updateUiState(
                                detailSleep.copy(sleep_date = tanggal)
                            )
                        }

                        tampilDatePicker = false
                    },
                    enabled = datePickerState.selectedDateMillis != null
                ) {
                    Text(stringResource(R.string.confirm))
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        tampilDatePicker = false
                    }
                ) {
                    Text(stringResource(R.string.cancel))
                }
            }
        ) {
            DatePicker(
                state = datePickerState,
                showModeToggle = false
            )
        }
    }

    // Bedtime Picker
    if (tampilBedtimePicker) {
        AlertDialog(
            onDismissRequest = {
                tampilBedtimePicker = false
            },
            title = {
                Text(stringResource(R.string.input_bedtime))
            },
            text = {
                TimePicker(state = bedtimePickerState)
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val waktu = String.format(
                            Locale.getDefault(),
                            "%02d:%02d",
                            bedtimePickerState.hour,
                            bedtimePickerState.minute
                        )

                        viewModel.updateUiState(
                            detailSleep.copy(bedtime = waktu)
                        )

                        tampilBedtimePicker = false
                    }
                ) {
                    Text(stringResource(R.string.confirm))
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        tampilBedtimePicker = false
                    }
                ) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }

    // Wake Time Picker
    if (tampilWakeTimePicker) {
        AlertDialog(
            onDismissRequest = {
                tampilWakeTimePicker = false
            },
            title = {
                Text(stringResource(R.string.input_wake_time))
            },
            text = {
                TimePicker(state = wakeTimePickerState)
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val waktu = String.format(
                            Locale.getDefault(),
                            "%02d:%02d",
                            wakeTimePickerState.hour,
                            wakeTimePickerState.minute
                        )

                        viewModel.updateUiState(
                            detailSleep.copy(wake_time = waktu)
                        )

                        tampilWakeTimePicker = false
                    }
                ) {
                    Text(stringResource(R.string.confirm))
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        tampilWakeTimePicker = false
                    }
                ) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }
}
