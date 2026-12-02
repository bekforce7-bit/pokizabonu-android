package uz.pokizabonu.home

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Cream = Color(0xFFF7F1E8)
private val Ink = Color(0xFF3D3934)
private val Sage = Color(0xFF71856B)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { BarakaApp() }
    }
}

@Composable
fun BarakaApp() {
    var page by remember { mutableStateOf("Bosh sahifa") }
    var theme by remember { mutableStateOf("Bej") }
    val pages = listOf("Bosh sahifa", "Farzandlar", "Tikuvchilik", "Budilniklar", "Xaridlar", "Budjet", "Retseptlar", "Uy ishlari", "Sozlamalar")
    val bg = when(theme) {
        "Pushti" -> Color(0xFFFFF0F4)
        "Yashil" -> Color(0xFFEEF4EC)
        "Qora" -> Color(0xFF252525)
        else -> Cream
    }
    val fg = if(theme == "Qora") Color.White else Ink
    MaterialTheme(colorScheme = lightColorScheme(primary = Sage, background = bg, surface = bg)) {
        Scaffold(containerColor = bg) { padding ->
            Column(Modifier.fillMaxSize().padding(padding).padding(18.dp)) {
                Text("Pokizabonu", fontSize = 28.sp, color = fg)
                Text("Uy bekasi yordamchisi", color = fg.copy(alpha=.7f))
                Spacer(Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    pages.take(3).forEach { p ->
                        FilterChip(selected = page == p, onClick = { page = p }, label = { Text(p) })
                    }
                }
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.weight(1f)) {
                    item {
                        Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                            Column(Modifier.padding(18.dp)) {
                                Text(if(page == "Bosh sahifa") "Xush kelibsiz!" else page, fontSize = 22.sp, color = Ink)
                                Text("Barcha muhim ishlaringiz bir joyda.", color = Ink.copy(alpha=.7f))
                            }
                        }
                    }
                    item { SectionCard("Farzandlar salomatligi", "Vitaminlar, dozalar, berilgan sanalar va emlashlar tarixini yuritish.") }
                    item { SectionCard("Tikuvchilik buyurtmalari", "Mijoz, kiyim turi, o‘lchamlar, dona, narx, avans va topshirish muddati.") }
                    item { SectionCard("Alohida budilniklar", "Vitamin, emlash, tikuv muddati va kundalik eslatmalar.") }
                    item { SectionCard("Uy boshqaruvi", "Xaridlar, oilaviy budjet, retseptlar va uy ishlari.") }
                    item {
                        Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                            Column(Modifier.padding(16.dp)) {
                                Text("Dizaynni tanlang", color = Ink, fontSize = 18.sp)
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    listOf("Bej","Pushti","Yashil","Qora").forEach {
                                        FilterChip(selected = theme == it, onClick = { theme = it }, label = { Text(it) })
                                    }
                                }
                            }
                        }
                    }
                }
                Text("OFFLINE ishlash uchun mo‘ljallangan • Android 14", color = fg.copy(alpha=.65f), fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun SectionCard(title: String, detail: String) {
    Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(Modifier.padding(16.dp)) {
            Text(title, color = Ink, fontSize = 18.sp)
            Spacer(Modifier.height(4.dp))
            Text(detail, color = Ink.copy(alpha=.72f))
        }
    }
}
