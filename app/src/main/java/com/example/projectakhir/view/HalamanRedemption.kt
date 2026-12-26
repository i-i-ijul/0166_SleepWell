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
import com.example.projectakhir.viewmodel.DetailProdukViewModel
import com.example.projectakhir.viewmodel.PenyediaViewModel
import com.example.projectakhir.viewmodel.RedemptionViewModel

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanRedemption(
    navController: NavController,
    detailProdukViewModel: DetailProdukViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    ),
    redemptionViewModel: RedemptionViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    )
) {
    val produkState by detailProdukViewModel.uiState.collectAsState()
    val redemptionState = redemptionViewModel.uiStateRedemption

    var tampilkanKonfirmasi by remember { mutableStateOf(false) }

    val produk = produkState.dataProduk
    val user = redemptionState.user

    val poinCukup = user != null &&
            produk != null &&
            user.total_poin >= produk.points_required

    val stokTersedia = produk != null && produk.stock > 0

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Konfirmasi Penukaran")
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
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            when {
                produkState.isLoading && produk == null -> {
                    CircularProgressIndicator()
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("Memuat informasi produk...")
                }

                produkState.errorMessage != null && produk == null -> {
                    Text(
                        text = produkState.errorMessage.orEmpty(),
                        color = MaterialTheme.colorScheme.error
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            detailProdukViewModel.getDetailProduk()
                        }
                    ) {
                        Text(stringResource(R.string.refresh))
                    }
                }

                produk != null -> {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 4.dp
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp)
                        ) {
                            Text(
                                text = "Ringkasan Produk",
                                style = MaterialTheme.typography.titleLarge
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            Text(
                                text = produk.product_name,
                                style = MaterialTheme.typography.headlineSmall
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = produk.description,
                                style = MaterialTheme.typography.bodyMedium
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            Text(
                                text = "Kategori: ${produk.category}"
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Poin dibutuhkan: ${produk.points_required} poin"
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Stok tersedia: ${produk.stock}"
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 4.dp
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp)
                        ) {
                            Text(
                                text = "Ringkasan Poin",
                                style = MaterialTheme.typography.titleLarge
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            when {
                                redemptionState.isLoadingUser -> {
                                    CircularProgressIndicator()
                                    Text("Memuat saldo poin...")
                                }

                                user != null -> {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text("Saldo poin kamu")
                                        Text("${user.total_poin} poin")
                                    }

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text("Poin penukaran")
                                        Text("${produk.points_required} poin")
                                    }

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text("Sisa poin")
                                        Text(
                                            if (poinCukup) {
                                                "${user.total_poin - produk.points_required} poin"
                                            } else {
                                                "Tidak mencukupi"
                                            },
                                            color = if (poinCukup) {
                                                MaterialTheme.colorScheme.primary
                                            } else {
                                                MaterialTheme.colorScheme.error
                                            }
                                        )
                                    }
                                }

                                else -> {
                                    Text(
                                        text = redemptionState.userErrorMessage
                                            ?: "Data pengguna belum tersedia.",
                                        color = MaterialTheme.colorScheme.error
                                    )

                                    TextButton(
                                        onClick = {
                                            redemptionViewModel.loadUser()
                                        }
                                    ) {
                                        Text("Muat Ulang Saldo")
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    if (redemptionState.isSuccess) {
                        Text(
                            text = redemptionState.successMessage.orEmpty(),
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                redemptionViewModel.resetState()
                                navController.popBackStack()
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Selesai")
                        }
                    } else {
                        if (redemptionState.errorMessage != null) {
                            Text(
                                text = redemptionState.errorMessage.orEmpty(),
                                color = MaterialTheme.colorScheme.error
                            )

                            Spacer(modifier = Modifier.height(12.dp))
                        }

                        Button(
                            onClick = {
                                tampilkanKonfirmasi = true
                            },
                            modifier = Modifier.fillMaxWidth(),
                            enabled = poinCukup &&
                                    stokTersedia &&
                                    !redemptionState.isLoading &&
                                    !redemptionState.isLoadingUser &&
                                    user != null
                        ) {
                            if (redemptionState.isLoading) {
                                CircularProgressIndicator()
                            } else {
                                Text("Tukarkan Produk")
                            }
                        }

                        if (user != null && !poinCukup) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Poin kamu belum mencukupi.",
                                color = MaterialTheme.colorScheme.error
                            )
                        }

                        if (!stokTersedia) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Stok produk sedang habis.",
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
        }
    }

    if (tampilkanKonfirmasi && produk != null) {
        AlertDialog(
            onDismissRequest = {
                tampilkanKonfirmasi = false
            },
            title = {
                Text("Konfirmasi Penukaran")
            },
            text = {
                Text(
                    "Apakah kamu yakin ingin menukarkan " +
                            "${produk.product_name} dengan " +
                            "${produk.points_required} poin?"
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        tampilkanKonfirmasi = false
                        redemptionViewModel.tukarkanProduk(
                            produk.id_product
                        )
                    }
                ) {
                    Text("Ya, Tukarkan")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        tampilkanKonfirmasi = false
                    }
                ) {
                    Text("Batal")
                }
            }
        )
    }
}
