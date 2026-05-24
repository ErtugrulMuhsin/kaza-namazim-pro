package com.kazanamazim.pro.ui

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.compose.BackHandler
import androidx.compose.animation.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.Canvas
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.Image
import com.kazanamazim.pro.R
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.kazanamazim.pro.data.NotificationFrequency

enum class Screen { MAIN, SETTINGS }

@Composable
fun MainScreen(viewModel: KazaViewModel) {
    val isFirstLaunch by viewModel.isFirstLaunch.collectAsState()
    var currentScreen by remember { mutableStateOf(Screen.MAIN) }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { }

    // First launch dialog
    if (isFirstLaunch) {
        FirstLaunchDialog(
            onSave = { frequency ->
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && frequency != NotificationFrequency.NONE) {
                    permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
                viewModel.saveNotificationPreference(frequency)
            },
            onCalculate = { missingDays ->
                viewModel.setAllKazas(missingDays)
            }
        )
    }

    when (currentScreen) {
        Screen.MAIN -> HomeScreen(
            viewModel = viewModel,
            onSettingsClick = { currentScreen = Screen.SETTINGS }
        )
        Screen.SETTINGS -> {
            BackHandler {
                currentScreen = Screen.MAIN
            }
            SettingsScreen(
                viewModel = viewModel,
                onBack = { currentScreen = Screen.MAIN }
            )
        }
    }
}

// ══════════════════════════════════════
// HOME SCREEN
// ══════════════════════════════════════
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(viewModel: KazaViewModel, onSettingsClick: () -> Unit) {
    val kaza by viewModel.kazaState.collectAsState()
    val totalKaza = kaza.sabah + kaza.ogle + kaza.ikindi + kaza.aksam + kaza.yatsi + kaza.vitir
    val maxDays = listOf(kaza.sabah, kaza.ogle, kaza.ikindi, kaza.aksam, kaza.yatsi, kaza.vitir).maxOrNull() ?: 0

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(
                top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding() + 16.dp,
                bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding() + 16.dp
            )
        ) {
            // Header row: Title + Settings icon
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column {
                        Text(
                            text = "Kaza Namazım",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Box(
                            modifier = Modifier
                                .width(48.dp)
                                .height(3.dp)
                                .clip(RoundedCornerShape(2.dp))
                                .background(MaterialTheme.colorScheme.primary)
                        )
                    }
                    IconButton(onClick = onSettingsClick) {
                        Icon(
                            imageVector = Icons.Outlined.Settings,
                            contentDescription = "Ayarlar",
                            tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Summary Card
            item {
                if (totalKaza > 0) ProgressCard(totalKaza, maxDays)
                else CompletedCard()
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }

            // Section Header
            item {
                Text(
                    text = "Namazlar",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(start = 4.dp, bottom = 4.dp)
                )
            }

            // Namaz Rows with Material Icons
            item { NamazRow(Icons.Outlined.WbSunny, "Sabah", kaza.sabah, viewModel::upSabah, viewModel::downSabah, viewModel::delSabah) }
            item { NamazRow(Icons.Outlined.LightMode, "Öğle", kaza.ogle, viewModel::upOgle, viewModel::downOgle, viewModel::delOgle) }
            item { NamazRow(Icons.Outlined.WbTwilight, "İkindi", kaza.ikindi, viewModel::upIkindi, viewModel::downIkindi, viewModel::delIkindi) }
            item { NamazRow(Icons.Outlined.Nightlight, "Akşam", kaza.aksam, viewModel::upAksam, viewModel::downAksam, viewModel::delAksam) }
            item { NamazRow(Icons.Outlined.DarkMode, "Yatsı", kaza.yatsi, viewModel::upYatsi, viewModel::downYatsi, viewModel::delYatsi) }
            item { NamazRow(Icons.Outlined.Star, "Vitir", kaza.vitir, viewModel::upVitir, viewModel::downVitir, viewModel::delVitir) }

            item { Spacer(modifier = Modifier.height(8.dp)) }
        }
    }
}

// ══════════════════════════════════════
// FULL SETTINGS SCREEN
// ══════════════════════════════════════
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(viewModel: KazaViewModel, onBack: () -> Unit) {
    val isDarkTheme by viewModel.isDarkTheme.collectAsState()
    val currentFrequency by viewModel.notificationFrequency.collectAsState()
    val kaza by viewModel.kazaState.collectAsState()
    var showNotificationPicker by remember { mutableStateOf(false) }
    var showAboutDialog by remember { mutableStateOf(false) }
    var showChangeModeDialog by remember { mutableStateOf(false) }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { }

    if (showChangeModeDialog) {
        ChangeModeDialog(
            onDismiss = { showChangeModeDialog = false },
            onReset = { viewModel.setAllKazas(0) },
            onCalculate = { missingDays -> viewModel.setAllKazas(missingDays) }
        )
    }

    if (showNotificationPicker) {
        NotificationPickerDialog(
            currentSelection = currentFrequency,
            onDismiss = { showNotificationPicker = false },
            onSave = { frequency ->
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && frequency != NotificationFrequency.NONE) {
                    permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
                viewModel.saveNotificationPreference(frequency)
                showNotificationPicker = false
            }
        )
    }

    if (showAboutDialog) {
        AboutDialog(onDismiss = { showAboutDialog = false })
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            contentPadding = PaddingValues(
                top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding() + 8.dp,
                bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding() + 16.dp
            )
        ) {
            // Back button
            item {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.offset(x = (-12).dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Geri",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            // Title
            item {
                Text(
                    text = "Ayarlar",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(2.dp))
                Box(
                    modifier = Modifier
                        .width(42.dp)
                        .height(3.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(MaterialTheme.colorScheme.primary)
                )
                Spacer(modifier = Modifier.height(24.dp))
            }

            // İstatistikler (Chart) Section
            item {
                SectionHeader("İstatistikler (Kılınan)")
                Spacer(modifier = Modifier.height(8.dp))
                KazaChart(kaza)
                Spacer(modifier = Modifier.height(24.dp))
            }

            // Appearance Section
            item {
                SectionHeader("Görünüm")
                Spacer(modifier = Modifier.height(8.dp))
            }

            item {
                SettingsToggleItem(
                    icon = Icons.Outlined.DarkMode,
                    title = "Koyu Tema",
                    subtitle = if (isDarkTheme) "Koyu tema etkin" else "Açık tema etkin",
                    checked = isDarkTheme,
                    onCheckedChange = { viewModel.toggleTheme() }
                )
            }

            // Kullanım Section
            item {
                Spacer(modifier = Modifier.height(24.dp))
                SectionHeader("Kullanım")
                Spacer(modifier = Modifier.height(8.dp))
            }

            item {
                SettingsClickItem(
                    icon = Icons.Outlined.Cached,
                    title = "Kullanım Amacını Değiştir",
                    subtitle = "Geçmiş verilerinizi sıfırlayarak modu değiştirin",
                    onClick = { showChangeModeDialog = true }
                )
            }

            // Notifications Section
            item {
                Spacer(modifier = Modifier.height(24.dp))
                SectionHeader("Bildirimler")
                Spacer(modifier = Modifier.height(8.dp))
            }

            item {
                SettingsClickItem(
                    icon = Icons.Outlined.Notifications,
                    title = "Bildirim Sıklığı",
                    subtitle = currentFrequency.label,
                    onClick = { showNotificationPicker = true }
                )
            }

            // About Section
            item {
                Spacer(modifier = Modifier.height(24.dp))
                SectionHeader("Hakkında")
                Spacer(modifier = Modifier.height(8.dp))
            }

            item {
                SettingsClickItem(
                    icon = Icons.Outlined.Info,
                    title = "Uygulama Hakkında",
                    subtitle = "Kaza Namazım Pro",
                    onClick = { showAboutDialog = true }
                )
            }

            item { Spacer(modifier = Modifier.height(32.dp)) }
        }
    }
}

// ══════════════════════════════════════
// SETTINGS COMPONENTS
// ══════════════════════════════════════
@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        fontSize = 13.sp,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.primary,
        letterSpacing = 0.5.sp,
        modifier = Modifier.padding(start = 4.dp)
    )
}

@Composable
fun SettingsToggleItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        tonalElevation = 0.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                    uncheckedThumbColor = MaterialTheme.colorScheme.outline,
                    uncheckedTrackColor = MaterialTheme.colorScheme.surfaceVariant
                )
            )
        }
    }
}

@Composable
fun SettingsClickItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        tonalElevation = 0.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

// ══════════════════════════════════════
// CHARTS
// ══════════════════════════════════════
@Composable
fun KazaChart(kaza: com.kazanamazim.pro.data.KazaNamaz) {
    val total = kaza.sabah_k + kaza.ogle_k + kaza.ikindi_k + kaza.aksam_k + kaza.yatsi_k + kaza.vitir_k

    val colors = listOf(
        Color(0xFFFFA726), // Sabah
        Color(0xFF29B6F6), // Ögle
        Color(0xFF66BB6A), // İkindi
        Color(0xFFAB47BC), // Aksam
        Color(0xFF5C6BC0), // Yatsi
        Color(0xFFEC407A)  // Vitir
    )
    val values = listOf(kaza.sabah_k, kaza.ogle_k, kaza.ikindi_k, kaza.aksam_k, kaza.yatsi_k, kaza.vitir_k)
    val names = listOf("Sabah", "Öğle", "İkindi", "Akşam", "Yatsı", "Vitir")

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        tonalElevation = 1.dp
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.size(160.dp)) {
                if (total == 0) {
                    Canvas(modifier = Modifier.size(160.dp)) {
                        drawArc(
                            color = Color.LightGray.copy(alpha=0.3f),
                            startAngle = 0f,
                            sweepAngle = 360f,
                            useCenter = false,
                            style = Stroke(width = 40f, cap = StrokeCap.Round),
                            size = Size(size.width, size.height)
                        )
                    }
                } else {
                    Canvas(modifier = Modifier.size(160.dp)) {
                        var startAngle = -90f
                        for (i in values.indices) {
                            val sweepAngle = (values[i].toFloat() / total.toFloat()) * 360f
                            if (sweepAngle > 0f) {
                                drawArc(
                                    color = colors[i],
                                    startAngle = startAngle,
                                    sweepAngle = sweepAngle,
                                    useCenter = false,
                                    style = Stroke(width = 40f, cap = StrokeCap.Butt),
                                    size = Size(size.width, size.height)
                                )
                                startAngle += sweepAngle
                            }
                        }
                    }
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "Kılınan", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                    Text(text = "$total", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                }
            }
            
            Spacer(modifier = Modifier.height(20.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Column {
                    for (i in 0..2) {
                        if (values[i] > 0 || total == 0) { // If total 0, show all with 0
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
                                Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(if(total==0) Color.LightGray.copy(alpha=0.5f) else colors[i]))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = "${names[i]}: ${values[i]}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface)
                            }
                        }
                    }
                }
                Column {
                    for (i in 3..5) {
                        if (values[i] > 0 || total == 0) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
                                Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(if(total==0) Color.LightGray.copy(alpha=0.5f) else colors[i]))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = "${names[i]}: ${values[i]}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface)
                            }
                        }
                    }
                }
            }
        }
    }
}

// ══════════════════════════════════════
// CARDS
// ══════════════════════════════════════
@Composable
fun ProgressCard(total: Int, maxDays: Int = 0) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.primaryContainer,
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Icon instead of emoji
            Icon(
                imageVector = Icons.Outlined.Mosque,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "$total",
                fontSize = 44.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Toplam Kaza Namazı",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
            )
            
            if (maxDays > 0) {
                Spacer(modifier = Modifier.height(16.dp))
                val years = maxDays / 365
                val months = (maxDays % 365) / 30
                val days = (maxDays % 365) % 30
                val estimateText = buildString {
                    if (years > 0) append("$years yıl ")
                    if (months > 0) append("$months ay ")
                    if (days > 0) append("$days gün")
                }.trim()

                val maxDays5 = kotlin.math.ceil(maxDays / 5.0).toInt()
                val years5 = maxDays5 / 365
                val months5 = (maxDays5 % 365) / 30
                val days5 = (maxDays5 % 365) % 30
                val estimateText5 = buildString {
                    if (years5 > 0) append("$years5 yıl ")
                    if (months5 > 0) append("$months5 ay ")
                    if (days5 > 0) append("$days5 gün")
                }.trim()

                Surface(
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Outlined.Schedule,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Günde 1 kaza ile: $estimateText",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Outlined.FlashOn,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Günde 5 vakit kaza ile: $estimateText5",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            } else {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Her kıldığınız namaz sizi hedefinize yaklaştırır",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.55f),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun CompletedCard() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.primaryContainer,
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Outlined.CheckCircle,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Hiç kaza namazınız yok",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Tebrikler, tüm namazlarınız tamam!",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.55f),
                textAlign = TextAlign.Center
            )
        }
    }
}

// ══════════════════════════════════════
// NAMAZ ROW
// ══════════════════════════════════════
@Composable
fun NamazRow(icon: ImageVector, name: String, count: Int, onUp: () -> Unit, onDown: () -> Unit, onDel: () -> Unit) {
    var showConfirmDialog by remember { mutableStateOf(false) }

    if (showConfirmDialog) {
        AlertDialog(
            onDismissRequest = { showConfirmDialog = false },
            title = {
                Text(
                    text = "Kaza Kılındı mı?", 
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            text = {
                Text(
                    text = "Bir adet $name namazı kazasını kıldınız mı?\n(Onaylarsanız borcunuzdan düşülecektir.)",
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                )
            },
            confirmButton = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = {
                            onDown()
                            showConfirmDialog = false
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Evet, Kıldım")
                    }
                    TextButton(
                        onClick = {
                            onDel() // Sadece Sil (Grafiğe / tamamlananlara eklemez)
                            showConfirmDialog = false
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                    ) {
                        Text("Yanlış Girişi Sil")
                    }
                    TextButton(
                        onClick = { showConfirmDialog = false },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.onSurface.copy(alpha=0.6f))
                    ) {
                        Text("İptal")
                    }
                }
            },
            dismissButton = {},
            shape = RoundedCornerShape(24.dp),
            containerColor = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp
        )
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 1.dp,
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = name,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilledIconButton(
                    onClick = { showConfirmDialog = true },
                    modifier = Modifier.size(38.dp),
                    shape = CircleShape,
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = if (count > 0) 
                            MaterialTheme.colorScheme.error.copy(alpha = 0.12f)
                        else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        contentColor = if (count > 0)
                            MaterialTheme.colorScheme.error
                        else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.3f)
                    ),
                    enabled = count > 0
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Remove,
                        contentDescription = "Azalt",
                        modifier = Modifier.size(18.dp)
                    )
                }

                Box(
                    modifier = Modifier
                        .widthIn(min = 48.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            if (count > 0) MaterialTheme.colorScheme.primaryContainer
                            else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
                        )
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = count.toString(),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (count > 0) MaterialTheme.colorScheme.primary
                               else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                FilledIconButton(
                    onClick = onUp,
                    modifier = Modifier.size(38.dp),
                    shape = CircleShape,
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Add,
                        contentDescription = "Artır",
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

// ══════════════════════════════════════
// ONBOARDING (FIRST LAUNCH DIALOG)
// ══════════════════════════════════════
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FirstLaunchDialog(onSave: (NotificationFrequency) -> Unit, onCalculate: (Int) -> Unit) {
    var step by remember { mutableStateOf(1) }
    var selectedMode by remember { mutableStateOf(0) } // 0=none, 1=Gunluk, 2=UzunVadeli
    
    var ageText by remember { mutableStateOf("") }
    var pubertyAgeText by remember { mutableStateOf("15") }
    var prayedYearsText by remember { mutableStateOf("0") }

    var selectedOption by remember { mutableStateOf(NotificationFrequency.ONCE_A_DAY) }
    val options = NotificationFrequency.values()

    Dialog(onDismissRequest = { }) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp,
            shadowElevation = 8.dp
        ) {
            when (step) {
                1 -> {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.Mosque, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(28.dp))
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Hoş Geldiniz!", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Kullanım amacınızı seçiniz:", fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                        Spacer(modifier = Modifier.height(16.dp))

                        ModeOptionCard(
                            title = "Günlük Takip",
                            desc = "Kısa süreli olan veya birkaç günlük kaza borçlarımı takip etmek istiyorum.",
                            selected = selectedMode == 1,
                            onClick = { selectedMode = 1 }
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        ModeOptionCard(
                            title = "Eski Namazları Kaza Etmek",
                            desc = "Ergenlikten bu yana olan eksiklerimi hesaplayıp uzun vadeli ödemek istiyorum.",
                            selected = selectedMode == 2,
                            onClick = { selectedMode = 2 }
                        )

                        Spacer(modifier = Modifier.height(24.dp))
                        Button(
                            onClick = {
                                if (selectedMode == 1) step = 3
                                else if (selectedMode == 2) step = 2
                            },
                            modifier = Modifier.fillMaxWidth(),
                            enabled = selectedMode != 0,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("İleri")
                        }
                    }
                }
                2 -> {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text("Kaza Hesaplayıcı", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Yaklaşık kaza borcunuzu hesaplayalım.", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha=0.7f))
                        Spacer(modifier = Modifier.height(16.dp))

                        OutlinedTextField(
                            value = ageText,
                            onValueChange = { ageText = it },
                            label = { Text("Şu Anki Yaşınız") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = pubertyAgeText,
                            onValueChange = { pubertyAgeText = it },
                            label = { Text("Ergenlik / Başlama Yaşı (Örn: 15)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = prayedYearsText,
                            onValueChange = { prayedYearsText = it },
                            label = { Text("Kıldığınız Süre (Yıl Olarak)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(24.dp))
                        Button(
                            onClick = {
                                val age = ageText.toIntOrNull() ?: 15
                                val puberty = pubertyAgeText.toIntOrNull() ?: 15
                                val prayed = prayedYearsText.toIntOrNull() ?: 0
                                
                                val missingYears = maxOf(0, (age - puberty) - prayed)
                                val missingDays = missingYears * 365
                                onCalculate(missingDays)
                                
                                step = 3
                            },
                            modifier = Modifier.fillMaxWidth(),
                            enabled = ageText.isNotEmpty(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Hesapla ve Devam Et")
                        }
                    }
                }
                3 -> {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text("Hatırlatıcı", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Kaza namazlarınızı hatırlatmamızı ne sıklıkla istersiniz?", fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                        Spacer(modifier = Modifier.height(16.dp))

                        options.forEach { option ->
                            Row(
                                Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .selectable(
                                        selected = (option == selectedOption),
                                        onClick = { selectedOption = option }
                                    )
                                    .then(
                                        if (option == selectedOption) Modifier.background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f))
                                        else Modifier
                                    )
                                    .padding(horizontal = 8.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(selected = (option == selectedOption), onClick = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(text = option.label, fontSize = 14.sp)
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))
                        Button(
                            onClick = { onSave(selectedOption) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Başlayalım")
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModeOptionCard(title: String, desc: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
        border = if (selected) androidx.compose.foundation.BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else null,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, fontWeight = FontWeight.Bold, color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(modifier = Modifier.height(4.dp))
            Text(desc, fontSize = 12.sp, color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha=0.8f) else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha=0.7f))
        }
    }
}

// ══════════════════════════════════════
// NOTIFICATION PICKER DIALOG
// ══════════════════════════════════════
@Composable
fun NotificationPickerDialog(
    currentSelection: NotificationFrequency,
    onDismiss: () -> Unit,
    onSave: (NotificationFrequency) -> Unit
) {
    var selectedOption by remember { mutableStateOf(currentSelection) }
    val options = NotificationFrequency.values()

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp,
            shadowElevation = 8.dp
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.Notifications,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Bildirim Sıklığı",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Borcunuz yoksa bildirim gönderilmez",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    modifier = Modifier.padding(start = 34.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))

                options.forEach { option ->
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .selectable(
                                selected = (option == selectedOption),
                                onClick = { selectedOption = option }
                            )
                            .then(
                                if (option == selectedOption)
                                    Modifier.background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f))
                                else Modifier
                            )
                            .padding(horizontal = 8.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = (option == selectedOption),
                            onClick = null,
                            colors = RadioButtonDefaults.colors(selectedColor = MaterialTheme.colorScheme.primary)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = option.label, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) { Text("İptal") }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = { onSave(selectedOption) },
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Kaydet")
                    }
                }
            }
        }
    }
}

// ══════════════════════════════════════
// ABOUT DIALOG
// ══════════════════════════════════════
@Composable
fun AboutDialog(onDismiss: () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp,
            shadowElevation = 8.dp
        ) {
            Column(
                modifier = Modifier.padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = R.drawable.app_logo),
                    contentDescription = "Uygulama Logosu",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.White),
                    contentScale = androidx.compose.ui.layout.ContentScale.Fit
                )

                Spacer(modifier = Modifier.height(24.dp))
                Divider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Geliştirici",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Ertuğrul Muhsin DANACI",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "Kaza namazlarınızı kolayca takip edin.\nTamamen güvenli.",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    textAlign = TextAlign.Center,
                    lineHeight = 20.sp
                )

                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Tamam")
                }
            }
        }
    }
}

// ══════════════════════════════════════
// ADS COMPONENT
// ══════════════════════════════════════
// ══════════════════════════════════════
// MODE CHANGER DIALOG
// ══════════════════════════════════════
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChangeModeDialog(onDismiss: () -> Unit, onReset: () -> Unit, onCalculate: (Int) -> Unit) {
    var step by remember { mutableStateOf(1) }
    var selectedMode by remember { mutableStateOf(0) }
    
    var ageText by remember { mutableStateOf("") }
    var pubertyAgeText by remember { mutableStateOf("15") }
    var prayedYearsText by remember { mutableStateOf("0") }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp,
            shadowElevation = 8.dp
        ) {
            when (step) {
                1 -> {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text("Amacı Değiştir", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "UYARI: Amacı değiştirirseniz mevcut kaza/borç verileriniz tamamen silinecek ve sıfırlanacaktır!",
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.error,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        ModeOptionCard(
                            title = "Günlük Takip",
                            desc = "Kısa süreli kaza takibi yapın (Veriler sıfırlanır).",
                            selected = selectedMode == 1,
                            onClick = { selectedMode = 1 }
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        ModeOptionCard(
                            title = "Eski Namazları Kaza Etmek",
                            desc = "Ergenlikten bu yana kazaları hesaplayın (Veriler sıfırlanır).",
                            selected = selectedMode == 2,
                            onClick = { selectedMode = 2 }
                        )

                        Spacer(modifier = Modifier.height(24.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                            TextButton(onClick = onDismiss) { Text("İptal") }
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(
                                onClick = {
                                    if (selectedMode == 1) {
                                        onReset()
                                        onDismiss()
                                    } else if (selectedMode == 2) {
                                        step = 2
                                    }
                                },
                                enabled = selectedMode != 0,
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("Devam Et")
                            }
                        }
                    }
                }
                2 -> {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text("Kaza Hesaplayıcı", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Yeni hesaplamayı yapalım.", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha=0.7f))
                        Spacer(modifier = Modifier.height(16.dp))

                        OutlinedTextField(
                            value = ageText,
                            onValueChange = { ageText = it },
                            label = { Text("Şu Anki Yaşınız") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = pubertyAgeText,
                            onValueChange = { pubertyAgeText = it },
                            label = { Text("Ergenlik / Başlama Yaşı") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = prayedYearsText,
                            onValueChange = { prayedYearsText = it },
                            label = { Text("Kıldığınız Süre (Yıl)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(24.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                            TextButton(onClick = onDismiss) { Text("İptal") }
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(
                                onClick = {
                                    val age = ageText.toIntOrNull() ?: 15
                                    val puberty = pubertyAgeText.toIntOrNull() ?: 15
                                    val prayed = prayedYearsText.toIntOrNull() ?: 0
                                    
                                    val missingYears = maxOf(0, (age - puberty) - prayed)
                                    val missingDays = missingYears * 365
                                    onCalculate(missingDays)
                                    onDismiss()
                                },
                                enabled = ageText.isNotEmpty(),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("Hesapla ve Başla")
                            }
                        }
                    }
                }
            }
        }
    }
}
