package com.example.projectakhir.uicontroller.route

import com.example.projectakhir.R

object DestinasiFormProduk : DestinasiNavigasi {
    override val route = "form_produk"
    override val titleRes = R.string.form_produk

    const val itemIdArg = "idProduk"
    val routeWithArgs = "$route/{$itemIdArg}"
}