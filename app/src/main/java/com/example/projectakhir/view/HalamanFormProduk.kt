
package com.example.projectakhir.uicontroller.view

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.projectakhir.R
import com.example.projectakhir.viewmodel.FormProdukViewModel
import com.example.projectakhir.viewmodel.PenyediaViewModel

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanFormProduk(
    navController: NavController,
    viewModel: FormProdukViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    )
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess) {
            navController.popBackStack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (viewModel.isEditMode) {
                            stringResource(R.string.edit_product)
                        } else {
                            stringResource(R.string.add_product)
                        }
                    )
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

        when {
            uiState.isLoading -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator()

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(stringResource(R.string.loading))
                }
            }

            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    OutlinedTextField(
                        value = uiState.namaProduk,
                        onValueChange = viewModel::onNamaProdukChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text(stringResource(R.string.product_name))
                        },
                        placeholder = {
                            Text(stringResource(R.string.input_product_name))
                        },
                        singleLine = true,
                        enabled = !uiState.isSaving
                    )

                    OutlinedTextField(
                        value = uiState.deskripsi,
                        onValueChange = viewModel::onDeskripsiChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text(stringResource(R.string.product_description))
                        },
                        placeholder = {
                            Text(stringResource(R.string.input_product_description))
                        },
                        minLines = 3,
                        enabled = !uiState.isSaving
                    )

                    OutlinedTextField(
                        value = uiState.kategori,
                        onValueChange = viewModel::onKategoriChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text(stringResource(R.string.product_category))
                        },
                        singleLine = true,
                        enabled = !uiState.isSaving
                    )

                    OutlinedTextField(
                        value = uiState.poin,
                        onValueChange = viewModel::onPoinChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text(stringResource(R.string.product_price_points))
                        },
                        placeholder = {
                            Text(stringResource(R.string.input_product_points))
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        singleLine = true,
                        enabled = !uiState.isSaving
                    )

                    OutlinedTextField(
                        value = uiState.stok,
                        onValueChange = viewModel::onStokChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text(stringResource(R.string.product_stock))
                        },
                        placeholder = {
                            Text(stringResource(R.string.input_product_stock))
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        singleLine = true,
                        enabled = !uiState.isSaving
                    )

                    if (uiState.errorMessage != null) {
                        Text(
                            text = uiState.errorMessage.orEmpty(),
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }

                    Button(
                        onClick = {
                            viewModel.simpanProduk()
                        },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = !uiState.isSaving
                    ) {
                        if (uiState.isSaving) {
                            CircularProgressIndicator()
                        } else {
                            Text(stringResource(R.string.save))
                        }
                    }

                    TextButton(
                        onClick = {
                            navController.popBackStack()
                        },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = !uiState.isSaving
                    ) {
                        Text(stringResource(R.string.cancel))
                    }
                }
            }
        }
    }
}
