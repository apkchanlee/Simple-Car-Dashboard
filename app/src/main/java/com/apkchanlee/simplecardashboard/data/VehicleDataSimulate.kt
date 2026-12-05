package com.apkchanlee.simplecardashboard.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.time.Duration.Companion.milliseconds

class VehicleDataSimulate {

    fun getVehicleData(): Flow<VehicleData> = flow {

        val states = listOf(
            VehicleData(0, false, false, "PARKED"),
            VehicleData(0, true, false, "READY"),
            VehicleData(25, true, false, "RIDING"),
            VehicleData(50, true, false, "ACCELERATING"),
            VehicleData(0, false, true, "MOTOR DISABLED")
        )

        while (true) {
            states.forEach { state ->
                emit(state)
                delay(1000.milliseconds)
            }
        }
    }
}