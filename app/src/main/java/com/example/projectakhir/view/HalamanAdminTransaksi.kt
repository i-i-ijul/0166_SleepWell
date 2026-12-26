
package com.example.projectakhir.view

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.projectakhir.R
import com.example.projectakhir.modeldata.DataRedemption
import com.example.projectakhir.viewmodel.AdminTransaksiViewModel
import com.example.projectakhir.viewmodel.PenyediaViewModel

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanAdminTransaksi(
    navController: NavController,
    viewModel: AdminTransaksiViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    )
) {
    val uiState by viewModel.uiState.collectAsState()

    var transaksiDipilih by remember {
        mutableStateOf<DataRedemption?>(null)
    }

    if (transaksiDipilih != null) {
        AlertDialog(
            onDismissRequest = {
                if (!uiState.isUpdating) {
                    transaksiDipilih = null
                }
            },
            title = {
                Text("Konfirmasi Transaksi")
            },
            text = {
                Text(
                    "Apakah kamu yakin ingin menyelesaikan transaksi " +
                            "#${transaksiDipilih?.id_transaksi}?"
                )
            },
            confirmButton = {
                TextButton(
                    enabled = !uiState.isUpdating,
                    onClick = {
                        transaksiDipilih?.let { transaksi ->
                            viewModel.selesaikanTransaksi(
                                transaksi.id_transaksi
                            )
                        }
                        transaksiDipilih = null
                    }
                ) {
                    Text(stringResource(R.string.confirm))
                }
            },
            dismissButton = {
                TextButton(
                    enabled = !uiState.isUpdating,
                    onClick = {
                        transaksiDipilih = null
                    }
                ) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.admin_transaksi))
                },
                navigationIcon = {
                    TextButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Text(stringResource(R.string.back))
                    }
                },
                actions = {
                    TextButton(
                        onClick = {
                            viewModel.getDataTransaksi()
                        },
                        enabled = !uiState.isLoading && !uiState.isUpdating
                    ) {
                        Text(stringResource(R.string.refresh))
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
        ) {

            if (uiState.successMessage != null) {
                Text(
                    text = uiState.successMessage.orEmpty(),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            if (uiState.errorMessage != null) {
                Text(
                    text = uiState.errorMessage.orEmpty(),
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            when {
                uiState.isLoading && uiState.daftarTransaksi.isEmpty() -> {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator()

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(stringResource(R.string.loading))
                    }
                }

                uiState.errorMessage != null &&
                        uiState.daftarTransaksi.isEmpty() -> {

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Button(
                            onClick = {
                                viewModel.resetMessage()
                                viewModel.getDataTransaksi()
                            }
                        ) {
                            Text(stringResource(R.string.refresh))
                        }
                    }
                }

                uiState.daftarTransaksi.isEmpty() -> {
                    Text(stringResource(R.string.empty_data))
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(
                            items = uiState.daftarTransaksi,
                            key = { it.id_transaksi }
                        ) { transaksi ->

                            KartuTransaksiAdmin(
                                transaksi = transaksi,
                                isUpdating = uiState.transaksiSedangDiupdate ==
                                        transaksi.id_transaksi,
                                onSelesaikan = {
                                    transaksiDipilih = transaksi
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun KartuTransaksiAdmin(
    transaksi: DataRedemption,
    isUpdating: Boolean,
    onSelesaikan: () -> Unit
) {
    val statusSelesai = transaksi.status.equals(
        "Selesai",
        ignoreCase = true
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "Transaksi #${transaksi.id_transaksi}",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text("ID Pengguna: ${transaksi.id_user}")

            Text("ID Produk: ${transaksi.id_product}")

            Text("Poin Digunakan: ${transaksi.points_spent}")

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Status",
                        style = MaterialTheme.typography.labelMedium
                    )

                    Text(
                        text = if (statusSelesai) {
                            stringResource(R.string.status_completed)
                        } else {
                            transaksi.status
                        },
                        color = if (statusSelesai) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.error
                        },
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                if (!statusSelesai) {
                    Button(
                        onClick = onSelesaikan,
                        enabled = !isUpdating
                    ) {
                        if (isUpdating) {
                            CircularProgressIndicator()
                        } else {
                            Text(
                                stringResource(R.string.update_status)
                            )
                        }
                    }
                }
            }
        }
    }
}
