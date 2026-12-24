package com.example.projectakhir.uicontroller.route

import com.example.projectakhir.R

object DestinasiDetailProduk : DestinasiNavigasi {
    override val route = "detail_produk"
    override val titleRes = R.string.detail_produk

    const val itemIdArg = "idProduk"
    val routeWithArgs = "$route/{$itemIdArg}"
}