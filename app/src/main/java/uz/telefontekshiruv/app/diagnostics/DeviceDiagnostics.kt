package uz.telefontekshiruv.app.diagnostics

import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.os.Build
import android.os.Environment
import android.os.StatFs
import android.hardware.Sensor
import android.hardware.SensorManager
import java.util.Locale

data class DeviceSnapshot(
    val manufacturer: String, val model: String, val androidVersion: String, val sdk: Int,
    val batteryPercent: Int?, val batteryTemperatureC: Float?, val charging: String,
    val ramTotalMb: Long, val ramAvailableMb: Long,
    val storageTotalGb: Double, val storageAvailableGb: Double, val sensors: List<String>
)

object DeviceDiagnostics {
    fun collect(context: Context): DeviceSnapshot {
        val battery = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        val level = battery?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: -1
        val scale = battery?.getIntExtra(BatteryManager.EXTRA_SCALE, -1) ?: -1
        val percent = if (level >= 0 && scale > 0) level * 100 / scale else null
        val rawTemp = battery?.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, -1) ?: -1
        val temp = if (rawTemp >= 0) rawTemp / 10f else null
        val status = battery?.getIntExtra(BatteryManager.EXTRA_STATUS, -1) ?: -1
        val charging = when (status) {
            BatteryManager.BATTERY_STATUS_CHARGING -> "Zaryadlanmoqda"
            BatteryManager.BATTERY_STATUS_FULL -> "To‘liq zaryadlangan"
            BatteryManager.BATTERY_STATUS_DISCHARGING -> "Zaryaddan foydalanmoqda"
            else -> "Noma’lum"
        }
        val am = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val memory = ActivityManager.MemoryInfo()
        am.getMemoryInfo(memory)
        val stat = StatFs(Environment.getDataDirectory().path)
        val total = stat.blockCountLong * stat.blockSizeLong
        val free = stat.availableBlocksLong * stat.blockSizeLong
        val gb = 1024.0 * 1024.0 * 1024.0
        val sm = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val sensors = sm.getSensorList(Sensor.TYPE_ALL).map { it.name }
            .filter { it.isNotBlank() }.distinct().sorted()
        return DeviceSnapshot(
            Build.MANUFACTURER.replaceFirstChar { it.titlecase(Locale.getDefault()) },
            Build.MODEL, Build.VERSION.RELEASE ?: "Noma’lum", Build.VERSION.SDK_INT,
            percent, temp, charging,
            memory.totalMem / (1024 * 1024), memory.availMem / (1024 * 1024),
            total / gb, free / gb, sensors
        )
    }
}
