
package com.example.projectakhir.uicontroller

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.projectakhir.R
import com.example.projectakhir.uicontroller.route.*
import com.example.projectakhir.view.HalamanAdmin
import com.example.projectakhir.view.HalamanAdminTransaksi
import com.example.projectakhir.view.HalamanDetailProduk
import com.example.projectakhir.view.HalamanDetailSleep
import com.example.projectakhir.view.HalamanEntrySleep
import com.example.projectakhir.view.HalamanFormProduk
import com.example.projectakhir.view.HalamanHome
import com.example.projectakhir.view.HalamanLaporan
import com.example.projectakhir.view.HalamanLogin
import com.example.projectakhir.view.HalamanProduk
import com.example.projectakhir.view.HalamanRedemption
import com.example.projectakhir.view.HalamanRegister
import com.example.projectakhir.view.HalamanRiwayat
import com.example.projectakhir.viewmodel.LoginViewModel
import com.example.projectakhir.viewmodel.RegisterViewModel
import com.example.projectakhir.viewmodel.PenyediaViewModel

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun SleepWellApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    HostNavigasi(
        navController = navController,
        modifier = modifier
    )
}
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiLogin.route,
        modifier = modifier
    ) {

        // LOGIN
        composable(DestinasiLogin.route) {

            val loginViewModel: LoginViewModel =
                viewModel(factory = PenyediaViewModel.Factory)

            val loginUiState by loginViewModel.uiState.collectAsState()

            if (loginUiState.isLoginSuccess) {
                DialogNotifikasi(
                    pesan = stringResource(R.string.login_success),
                    berhasil = true,
                    onDismiss = {

                        val destination = when (
                            loginUiState.role?.lowercase()
                        ) {
                            "user" -> DestinasiHomeUser.route
                            "admin" -> DestinasiHomeAdmin.route
                            else -> null
                        }

                        loginViewModel.resetLoginState()

                        if (destination != null) {
                            navController.navigate(destination) {
                                popUpTo(DestinasiLogin.route) {
                                    inclusive = true
                                }
                                launchSingleTop = true
                            }
                        }
                    }
                )
            } else if (loginUiState.hasError) {
                DialogNotifikasi(
                    pesan = loginUiState.errorMessage
                        ?: stringResource(R.string.login_failed),
                    berhasil = false,
                    onDismiss = {
                        loginViewModel.resetLoginState()
                    }
                )
            }

            HalamanLogin(
                onLogin = { email, password ->
                    loginViewModel.login(email, password)
                },
                onRegisterClick = {
                    navController.navigate(DestinasiRegister.route)
                }
            )
        }

        // REGISTER
        composable(DestinasiRegister.route) {

            val registerViewModel: RegisterViewModel =
                viewModel(factory = PenyediaViewModel.Factory)

            val registerUiState by registerViewModel.uiState.collectAsState()

            if (registerUiState.isRegisterSuccess) {
                DialogNotifikasi(
                    pesan = stringResource(R.string.register_success),
                    berhasil = true,
                    onDismiss = {

                        registerViewModel.resetRegisterState()

                        navController.navigate(DestinasiLogin.route) {
                            popUpTo(DestinasiRegister.route) {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    }
                )
            } else if (registerUiState.hasError) {
                DialogNotifikasi(
                    pesan = registerUiState.errorMessage
                        ?: stringResource(R.string.register_failed),
                    berhasil = false,
                    onDismiss = {
                        registerViewModel.resetRegisterState()
                    }
                )
            }

            HalamanRegister(
                onRegister = { nama, email, password ->
                    registerViewModel.register(
                        username = nama,
                        email = email,
                        password = password
                    )
                },
                onLoginClick = {
                    navController.popBackStack()
                }
            )
        }

        // HOME USER
        composable(DestinasiHomeUser.route) {
            HalamanHome(navController = navController)
        }

        // ENTRY SLEEP
        composable(DestinasiEntrySleep.route) {
            HalamanEntrySleep(navController = navController)
        }

        // DETAIL SLEEP
        composable(
            route = DestinasiDetailSleep.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiDetailSleep.itemIdArg) {
                    type = NavType.IntType
                }
            )
        ) {
            HalamanDetailSleep(
                navigateBack = {
                    navController.popBackStack()
                }
            )
        }

        // REPORT
        composable(DestinasiReport.route) {
            HalamanLaporan(navController = navController)
        }

        // DETAIL PRODUK
        composable(
            route = DestinasiDetailProduk.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiDetailProduk.itemIdArg) {
                    type = NavType.IntType
                }
            )
        ) {
            HalamanDetailProduk(navController = navController)
        }

        // PRODUK
        composable(DestinasiProduk.route) {
            HalamanProduk(navController = navController)
        }

        // REDEMPTION
        composable(
            route = DestinasiRedemption.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiRedemption.itemIdArg) {
                    type = NavType.IntType
                }
            )
        ) {
            HalamanRedemption(navController = navController)
        }

        // RIWAYAT PENUKARAN
        composable(DestinasiRiwayat.route) {
            HalamanRiwayat(navController = navController)
        }

        // HOME ADMIN
        composable(DestinasiHomeAdmin.route) {
            HalamanAdmin(navController = navController)
        }

        // ADMIN TRANSAKSI
        composable(DestinasiAdminTransaksi.route) {
            HalamanAdminTransaksi(navController = navController)
        }

        // FORM PRODUK
        composable(DestinasiFormProduk.route) {
            HalamanFormProduk(navController = navController)
        }

        // FORM PRODUK DENGAN ID
        composable(
            route = DestinasiFormProduk.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiFormProduk.itemIdArg) {
                    type = NavType.IntType
                }
            )
        ) {
            HalamanFormProduk(navController = navController)
        }
    }
}
