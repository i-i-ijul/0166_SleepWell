package com.example.projectakhir.uicontroller.route

import com.example.projectakhir.R

object DestinasiRedemption : DestinasiNavigasi {
    override val route = "redemption"
    override val titleRes = R.string.reward

    const val itemIdArg = "idProduk"
    val routeWithArgs = "$route/{$itemIdArg}"
}