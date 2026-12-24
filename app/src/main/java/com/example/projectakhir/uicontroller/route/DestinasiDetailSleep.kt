package com.example.projectakhir.uicontroller.route

import com.example.projectakhir.R

object DestinasiDetailSleep : DestinasiNavigasi {
    override val route = "detail_sleep"
    override val titleRes = R.string.detail_sleep

    const val itemIdArg = "idTidur"
    val routeWithArgs = "$route/{$itemIdArg}"
}