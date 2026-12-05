package com.apkchanlee.simplecardashboard.data

data class VehicleData(
    val speed: Int = 0,
    val motorOn: Boolean = false,
    val killSwitchActive: Boolean = false,
    val status: String = "PARKED"
)