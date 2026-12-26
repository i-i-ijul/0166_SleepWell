
package com.example.projectakhir.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.projectakhir.R
import com.example.projectakhir.uicontroller.DialogNotifikasi

@Composable
fun HalamanRegister(
    onRegister: (String, String, String) -> Unit,
    onLoginClick: () -> Unit
) {
    var nama by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var pesanValidasi by remember { mutableStateOf<String?>(null) }

    // Mengambil seluruh pesan validasi dari strings.xml
    val errorNama = stringResource(R.string.error_empty_name)
    val errorEmail = stringResource(R.string.error_empty_email)
    val errorEmailInvalid = stringResource(R.string.error_invalid_email)
    val errorPassword = stringResource(R.string.error_empty_password)
    val errorKonfirmasi = stringResource(R.string.error_empty_field)
    val errorPasswordMismatch =
        stringResource(R.string.error_password_mismatch)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = stringResource(R.string.register_description),
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(32.dp))

        // NAMA
        OutlinedTextField(
            value = nama,
            onValueChange = {
                nama = it
            },
            label = {
                Text(stringResource(R.string.name))
            },
            placeholder = {
                Text(stringResource(R.string.input_name))
            },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // EMAIL
        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
            },
            label = {
                Text(stringResource(R.string.email))
            },
            placeholder = {
                Text(stringResource(R.string.input_email))
            },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // PASSWORD
        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
            },
            label = {
                Text(stringResource(R.string.password))
            },
            placeholder = {
                Text(stringResource(R.string.input_password))
            },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // KONFIRMASI PASSWORD
        OutlinedTextField(
            value = confirmPassword,
            onValueChange = {
                confirmPassword = it
            },
            label = {
                Text(stringResource(R.string.confirm_password))
            },
            placeholder = {
                Text(stringResource(R.string.input_confirm_password))
            },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        // TOMBOL REGISTER
        Button(
            onClick = {
                pesanValidasi = when {
                    nama.isBlank() -> errorNama

                    email.isBlank() -> errorEmail

                    !android.util.Patterns.EMAIL_ADDRESS
                        .matcher(email.trim())
                        .matches() -> errorEmailInvalid

                    password.isBlank() -> errorPassword

                    confirmPassword.isBlank() -> errorKonfirmasi

                    password != confirmPassword -> errorPasswordMismatch

                    else -> null
                }

                if (pesanValidasi == null) {
                    onRegister(
                        nama.trim(),
                        email.trim(),
                        password
                    )
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.register_button))
        }

        Spacer(modifier = Modifier.height(16.dp))

        // KEMBALI KE LOGIN
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(stringResource(R.string.have_account))

            Spacer(modifier = Modifier.width(4.dp))

            TextButton(
                onClick = onLoginClick
            ) {
                Text(stringResource(R.string.login_here))
            }
        }
    }

    // POPUP VALIDASI INPUT
    pesanValidasi?.let { pesan ->
        DialogNotifikasi(
            pesan = pesan,
            berhasil = false,
            onDismiss = {
                pesanValidasi = null
            }
        )
    }
}
