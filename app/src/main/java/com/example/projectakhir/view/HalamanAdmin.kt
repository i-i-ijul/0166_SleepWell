
package com.example.projectakhir.view

import android.os.Build
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.projectakhir.R
import com.example.projectakhir.modeldata.DataProduct
import com.example.projectakhir.uicontroller.route.DestinasiAdminTransaksi
import com.example.projectakhir.uicontroller.route.DestinasiFormProduk
import com.example.projectakhir.uicontroller.route.DestinasiHomeAdmin
import com.example.projectakhir.uicontroller.route.DestinasiLogin
import com.example.projectakhir.viewmodel.AdminViewModel
import com.example.projectakhir.viewmodel.LogoutViewModel
import com.example.projectakhir.viewmodel.PenyediaViewModel

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanAdmin(
    navController: NavHostController,
    viewModel: AdminViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    ),
    logoutViewModel: LogoutViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    )
) {
    val uiState by viewModel.uiState.collectAsState()
    val logoutUiState by logoutViewModel.uiState.collectAsState()

    var kataKunci by rememberSaveable {
        mutableStateOf("")
    }

    var produkDipilih by remember {
        mutableStateOf<DataProduct?>(null)
    }

    var tampilkanDialogLogout by remember {
        mutableStateOf(false)
    }

    val snackbarHostState = remember {
        SnackbarHostState()
    }

    // Menampilkan pesan produk.
    LaunchedEffect(uiState.errorMessage, uiState.successMessage) {
        val pesan = uiState.errorMessage ?: uiState.successMessage

        if (pesan != null) {
            snackbarHostState.showSnackbar(pesan)
            viewModel.resetMessage()
        }
    }

    // Menangani hasil logout.
    LaunchedEffect(logoutUiState.isLogoutSuccess) {
        if (logoutUiState.isLogoutSuccess) {

            val pesan = logoutUiState.warningMessage

            Toast.makeText(
                navController.context,
                pesan ?: "Logout berhasil.",
                Toast.LENGTH_SHORT
            ).show()

            logoutViewModel.resetLogoutState()

            navController.navigate(DestinasiLogin.route) {
                popUpTo(DestinasiHomeAdmin.route) {
                    inclusive = true
                }
                launchSingleTop = true
            }
        }
    }

    val daftarProdukFilter = uiState.daftarProduk.filter { produk ->
        produk.product_name.contains(kataKunci, ignoreCase = true) ||
                produk.category.contains(kataKunci, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.home_admin))
                },
                actions = {
                    TextButton(
                        onClick = {
                            viewModel.getDataProduk()
                        }
                    ) {
                        Text(stringResource(R.string.refresh))
                    }

                    TextButton(
                        onClick = {
                            tampilkanDialogLogout = true
                        },
                        enabled = !logoutUiState.isLoading
                    ) {
                        Text("Logout")
                    }
                }
            )
        },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate(DestinasiFormProduk.route)
                }
            ) {
                Text("+")
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            Text(
                text = stringResource(R.string.product_detail),
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = kataKunci,
                onValueChange = {
                    kataKunci = it
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(stringResource(R.string.product_search))
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    navController.navigate(DestinasiAdminTransaksi.route)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.transaction_list))
            }

            Spacer(modifier = Modifier.height(16.dp))

            when {
                uiState.isLoading && uiState.daftarProduk.isEmpty() -> {
                    Text(
                        text = stringResource(R.string.loading),
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                }

                uiState.errorMessage != null && uiState.daftarProduk.isEmpty() -> {
                    Text(
                        text = uiState.errorMessage ?: "",
                        color = MaterialTheme.colorScheme.error
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = {
                            viewModel.getDataProduk()
                        }
                    ) {
                        Text(stringResource(R.string.refresh))
                    }
                }

                daftarProdukFilter.isEmpty() -> {
                    Text(
                        text = stringResource(R.string.empty_data),
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                }

                else -> {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(
                            items = daftarProdukFilter,
                            key = { it.id_product }
                        ) { produk ->

                            KartuProdukAdmin(
                                produk = produk,
                                onEdit = {
                                    navController.navigate(
                                        "${DestinasiFormProduk.route}/${produk.id_product}"
                                    )
                                },
                                onDelete = {
                                    produkDipilih = produk
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    // Dialog konfirmasi hapus produk.
    produkDipilih?.let { produk ->

        AlertDialog(
            onDismissRequest = {
                produkDipilih = null
            },
            title = {
                Text(stringResource(R.string.delete_product))
            },
            text = {
                Text(stringResource(R.string.product_delete_confirmation))
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.hapusProduk(produk.id_product)
                        produkDipilih = null
                    }
                ) {
                    Text(stringResource(R.string.confirm))
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        produkDipilih = null
                    }
                ) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }

    // Dialog konfirmasi logout.
    if (tampilkanDialogLogout) {

        AlertDialog(
            onDismissRequest = {
                if (!logoutUiState.isLoading) {
                    tampilkanDialogLogout = false
                }
            },
            title = {
                Text("Konfirmasi Logout")
            },
            text = {
                Text(
                    if (logoutUiState.isLoading) {
                        "Sedang melakukan logout..."
                    } else {
                        "Apakah kamu yakin ingin keluar dari akun admin?"
                    }
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        logoutViewModel.logout()
                    },
                    enabled = !logoutUiState.isLoading
                ) {
                    Text(
                        if (logoutUiState.isLoading) {
                            "Memproses..."
                        } else {
                            "Logout"
                        }
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        tampilkanDialogLogout = false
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
private fun KartuProdukAdmin(
    produk: DataProduct,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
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
                text = produk.product_name,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = produk.category,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = produk.description,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "${produk.points_required} ${
                    stringResource(R.string.product_price_points)
                }"
            )

            Text(
                text = "${stringResource(R.string.product_stock)}: ${produk.stock}"
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                OutlinedButton(
                    onClick = onEdit
                ) {
                    Text(stringResource(R.string.edit))
                }

                Spacer(modifier = Modifier.padding(horizontal = 4.dp))

                Button(
                    onClick = onDelete
                ) {
                    Text(stringResource(R.string.delete))
                }
            }
        }
    }
}
