package uz.telefontekshiruv.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import uz.telefontekshiruv.app.diagnostics.DeviceDiagnostics
import uz.telefontekshiruv.app.diagnostics.DeviceSnapshot
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { Surface(Modifier.fillMaxSize()) { DiagnosticsScreen() } } }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DiagnosticsScreen() {
    val context = LocalContext.current
    var snapshot by remember { mutableStateOf(DeviceDiagnostics.collect(context)) }
    Scaffold(topBar = { TopAppBar(title = { Text("Telefon Tekshiruv") }) }) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text("Qurilma diagnostikasi", style = MaterialTheme.typography.headlineSmall)
                Text("Android tizimi ochiq taqdim etadigan ma’lumotlar.")
            }
            item { InfoCard("Qurilma", listOf(
                "Ishlab chiqaruvchi" to snapshot.manufacturer,
                "Model" to snapshot.model,
                "Android" to snapshot.androidVersion,
                "API darajasi" to snapshot.sdk.toString()
            )) }
            item { InfoCard("Batareya", listOf(
                "Zaryad" to (snapshot.batteryPercent?.let { "$it%" } ?: "Mavjud emas"),
                "Harorat" to (snapshot.batteryTemperatureC?.let { String.format(Locale.US, "%.1f °C", it) } ?: "Mavjud emas"),
                "Holat" to snapshot.charging
            )) }
            item { InfoCard("Xotira", listOf(
                "RAM jami" to "${snapshot.ramTotalMb} MB",
                "RAM bo‘sh" to "${snapshot.ramAvailableMb} MB",
                "Ichki xotira jami" to String.format(Locale.US, "%.2f GB", snapshot.storageTotalGb),
                "Ichki xotira bo‘sh" to String.format(Locale.US, "%.2f GB", snapshot.storageAvailableGb)
            )) }
            item {
                InfoCard("Aniqlangan sensorlar (${snapshot.sensors.size})",
                    if (snapshot.sensors.isEmpty()) listOf("Sensorlar" to "Aniqlanmadi")
                    else snapshot.sensors.mapIndexed { i, name -> "Sensor ${i + 1}" to name })
            }
            item {
                Button(onClick = { snapshot = DeviceDiagnostics.collect(context) }, modifier = Modifier.fillMaxWidth()) {
                    Text("Qayta tekshirish")
                }
            }
            item {
                Text(
                    "Muhim: bu versiya ekran, touch, kamera, mikrofon, dinamik, tugmalar yoki batareya eskirish darajasini hali sinamaydi. Sensor ro‘yxati sensorning ishlashini isbotlamaydi.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun InfoCard(title: String, rows: List<Pair<String, String>>) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            rows.forEach { (label, value) ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(label, modifier = Modifier.weight(1f))
                    Text(value, modifier = Modifier.weight(1f))
                }
            }
        }
    }
}
