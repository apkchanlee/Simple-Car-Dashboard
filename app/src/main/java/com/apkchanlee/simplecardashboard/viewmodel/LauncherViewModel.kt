package com.apkchanlee.simplecardashboard.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.apkchanlee.simplecardashboard.data.VehicleData
import com.apkchanlee.simplecardashboard.data.VehicleDataSimulate
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LauncherViewModel : ViewModel() {

    private val simulator = VehicleDataSimulate()
    private val _vehicleData = MutableStateFlow(VehicleData())

    val vehicleData: StateFlow<VehicleData> = _vehicleData

    init {
        viewModelScope.launch {
            simulator.getVehicleData().collect {
                _vehicleData.value = it
            }
        }
    }
}