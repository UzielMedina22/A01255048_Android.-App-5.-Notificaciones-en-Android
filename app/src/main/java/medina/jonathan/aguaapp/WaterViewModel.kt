package medina.jonathan.aguaapp

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class WaterViewModel: ViewModel() {
    val records = mutableStateListOf<WaterRecord>()
    val isMonitoring = mutableStateOf(false)

    fun addRecord() {
        records.add(0, WaterRecord())
    }

    fun updateRecord(
        idx: Int, drankWater: Boolean
    ) {
        if (idx in records.indices) {
            records[idx] = records[idx].copy(drankWater = drankWater)
        }
    }
}